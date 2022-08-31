package com.eighttree.bklogs.common.handler;

import cn.hutool.core.text.AntPathMatcher;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.util.TokenUtil;
import com.eighttree.bklogs.redis.service.RedisService;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * token过滤器
 *
 * @author Eighttree
 */
@Slf4j
@Component
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    /**
     * 跳过的路径
     */
    public static final String SKIP_URL = "/login/*";
    @Resource
    RedisService<UserDetailDTO> redisService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //获取访问路径
        String url = request.getRequestURI();
        //匹配路径是否应当跳过
        AntPathMatcher antPathMatcher = new AntPathMatcher();
        if (antPathMatcher.match(SKIP_URL, url)) {
            filterChain.doFilter(request, response);
            return;
        }
        log.debug("进行token校验");
        String token = request.getHeader("Authorization");
        //token为空直接放行
        if (!StringUtils.hasText(token)) {
            log.debug("token为空");
            filterChain.doFilter(request, response);
            return;
        }
        token = token.split(" ")[1];
        String username;
        try {
            Claims claims = TokenUtil.paresJwt(token);
            username = (String) claims.get(CommonConst.USERNAME);
        } catch (Exception e) {
            log.error("token校验错误：{}", e.getMessage());
            e.printStackTrace();
            filterChain.doFilter(request, response);
            return;
        }

        UserDetailDTO user = this.redisService.get(CommonConst.USER_DETAIL + username);
        if (user == null) {
            log.error("redis中没有用户信息");
            filterChain.doFilter(request, response);
            return;
        }
        log.debug("获取用户-----> {}", username);
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        filterChain.doFilter(request, response);
    }
}
