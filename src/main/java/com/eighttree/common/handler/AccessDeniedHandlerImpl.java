package com.eighttree.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.common.constant.CommonConst;
import com.eighttree.common.util.ApiResult;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 权限不足处理
 *
 * @author Eighttree
 */
@Component
public class AccessDeniedHandlerImpl extends ApiResult implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setContentType(CommonConst.APPLICATION_JSON);
        response.getWriter().write(JSON.toJSONString(failure("用户权限不足")));
    }
}
