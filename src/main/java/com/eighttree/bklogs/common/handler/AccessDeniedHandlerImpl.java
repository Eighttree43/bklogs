package com.eighttree.bklogs.common.handler;

import com.alibaba.fastjson.JSON;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.enums.ApiResultCode;
import com.eighttree.bklogs.common.util.ApiResult;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class AccessDeniedHandlerImpl extends ApiResult implements AccessDeniedHandler {
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setContentType(CommonConst.APPLICATION_JSON);
        log.error(accessDeniedException.getMessage());
        response.getWriter().write(JSON.toJSONString(failure(
                ApiResultCode.NO_AUTHORITIES.getStatus(),
                ApiResultCode.NO_AUTHORITIES.getDesc(),
                accessDeniedException.getMessage()
        )));
    }
}
