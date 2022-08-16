package com.eighttree.bklogs.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.util.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录失败处理
 *
 * @author Eighttree
 */
@Component
@Slf4j
public class AuthenticationFailHandlerImpl extends ApiResult
        implements AuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        response.setContentType(CommonConst.APPLICATION_JSON);
        log.error(exception.getMessage());
        response.getWriter().write(JSON.toJSONString(failure(exception.getMessage())));
    }
}
