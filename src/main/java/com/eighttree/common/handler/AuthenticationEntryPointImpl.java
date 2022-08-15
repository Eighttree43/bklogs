package com.eighttree.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.common.constant.CommonConst;
import com.eighttree.common.util.ApiResult;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 未登录处理
 *
 * @author Eighttree
 */
@Component
public class AuthenticationEntryPointImpl extends ApiResult implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setContentType(CommonConst.APPLICATION_JSON);
        response.getWriter().write(JSON.toJSONString(failure("用户未登录")));
    }
}
