package com.eighttree.bklogs.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.util.ApiResult;
import com.eighttree.bklogs.common.util.UserUtils;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录成功处理
 *
 * @author Eighttree
 */
@Component
public class AuthenticationSuccessHandlerImpl extends ApiResult
        implements AuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        UserDetailDTO userDetailDTO = UserUtils.getLoginUser();
        response.setContentType(CommonConst.APPLICATION_JSON);
        response.getWriter().write(JSON.toJSONString(success(userDetailDTO)));
    }
}