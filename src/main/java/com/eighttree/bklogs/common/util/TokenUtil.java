package com.eighttree.bklogs.common.util;

import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.GrantedAuthority;

import java.util.*;
import java.util.stream.Collectors;

/**
 * jwt工具
 *
 * @author Eighttree
 */
public class TokenUtil {

    /**
     * 生成token
     *
     * @param user 登录用户
     * @return token
     */
    public static String getToken(UserDetailDTO user) {
        //创建头部信息
        Map<String, Object> header = new HashMap<>(2);
        header.put("typ", "JWT");
        header.put("alg", "HS512");
        //添加载荷信息
        Map<String, Object> claims = new HashMap<>(2);
        claims.put(CommonConst.USER_ID, user.getId());
        claims.put(CommonConst.USERNAME, user.getUsername());
        claims.put(CommonConst.USER_AUTHORITIES, authoritiesToArray(user.getAuthorities()));
        //生成token的时间
        long nowTime = System.currentTimeMillis();
        JwtBuilder builder = Jwts.builder()
                //设置头部信息
                .setHeader(header)
                //设置载荷信息
                .setClaims(claims)
                // iat(issuedAt)：jwt的签发时间
                .setIssuedAt(new Date(nowTime))
                //jwt所面向的用户，放登录的用户名，一个json格式的字符串，可存放userid，roldid之类，作为用户的唯一标志
                .setSubject(user.getUsername())
                //设置签名，使用的是签名算法和签名使用的秘钥
                .signWith(SignatureAlgorithm.HS512, CommonConst.JWT_SECRET);
        //设置过期时间
        if (CommonConst.EXPIRE_TIME > 0) {
            long exp = nowTime + CommonConst.EXPIRE_TIME;
            builder.setExpiration(new Date(exp));
        }
        return builder.compact();
    }

    /**
     * 解析token
     *
     * @param token token
     * @return 载荷信息
     */
    public static Claims paresJwt(String token) {

        return Jwts.parser().setSigningKey(CommonConst.JWT_SECRET).parseClaimsJws(token).getBody();
    }

    private static List<String> authoritiesToArray(Collection<? extends GrantedAuthority> authorities) {
        return authorities.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
    }
}
