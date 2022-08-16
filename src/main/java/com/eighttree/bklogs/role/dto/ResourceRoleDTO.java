package com.eighttree.bklogs.role.dto;

import lombok.Data;

import java.util.List;

/**
 * @author Eighttree
 */
@Data
public class ResourceRoleDTO {
    /**
     * 资源id
     */
    private Integer resourceId;

    /**
     * 路径
     */
    private String url;

    /**
     * 请求方式
     */
    private String requestMethod;

    /**
     * 角色id
     */
    private List<String> roleList;
}
