package com.eighttree.bklogs.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.util.ApiResult;
import com.eighttree.bklogs.common.util.TokenUtil;
import com.eighttree.bklogs.redis.service.RedisService;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 登录成功处理
 *
 * @author Eighttree
 */
@Component
public class AuthenticationSuccessHandlerImpl extends ApiResult implements AuthenticationSuccessHandler {
    @Resource
    RedisService<UserDetailDTO> redisService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        UserDetailDTO userDetailDTO = (UserDetailDTO) authentication.getPrincipal();
        Map<String, Object> map = new HashMap<>(2);
        String token = TokenUtil.getToken(userDetailDTO);
        map.put("token", token);
        map.put("user", userDetailDTO);
        //将用户信息存入redis中
        redisService.set(CommonConst.USER_DETAIL + userDetailDTO.getUsername(), userDetailDTO, 1, TimeUnit.DAYS);
        response.setContentType(CommonConst.APPLICATION_JSON);
        response.getWriter().write(JSON.toJSONString(success(map)));
    }
}