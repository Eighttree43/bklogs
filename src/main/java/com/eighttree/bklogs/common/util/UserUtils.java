package com.eighttree.bklogs.common.util;

import com.eighttree.bklogs.user.dto.UserDetailDTO;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 用户工具类
 *
 * @author Eighttree
 */
public class UserUtils {
    /**
     * 获取登录用户信息
     *
     * @return 登录用户
     */
    public static UserDetailDTO getLoginUser() {
        return (UserDetailDTO) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
