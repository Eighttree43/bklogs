package com.eighttree.bklogs.user.dto;

import com.eighttree.bklogs.common.util.PageUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 查询用户命令
 *
 * @author Eighttree
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class UserSelectCommand extends PageUtil {
    /**
     * 用户名
     */
    private String username;
    /**
     * 邮箱
     */
    private String email;
}
