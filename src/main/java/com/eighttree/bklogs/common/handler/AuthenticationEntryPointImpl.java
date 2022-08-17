package com.eighttree.bklogs.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.enums.ApiResultCode;
import com.eighttree.bklogs.common.util.ApiResult;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class AuthenticationEntryPointImpl extends ApiResult implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setContentType(CommonConst.APPLICATION_JSON);
        log.error(authException.getMessage());
        authException.printStackTrace();
        response.getWriter().write(JSON.toJSONString(failure(ApiResultCode.UN_LOGIN.getStatus(), ApiResultCode.UN_LOGIN.getDesc(), authException.getMessage())));
    }
}
