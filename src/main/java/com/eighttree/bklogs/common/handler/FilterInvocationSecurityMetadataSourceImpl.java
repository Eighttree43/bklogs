package com.eighttree.bklogs.common.handler;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.text.AntPathMatcher;
import com.eighttree.bklogs.role.dao.RoleDao;
import com.eighttree.bklogs.role.dto.ResourceRoleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Collection;
import java.util.List;

/**
 * 接口拦截规则
 *
 * @author Eighttree
 */
@Component
public class FilterInvocationSecurityMetadataSourceImpl implements FilterInvocationSecurityMetadataSource {
    /**
     * 资源角色列表
     */
    private static List<ResourceRoleDTO> resourceRoleList;
    @Autowired
    RoleDao roleDao;

    /**
     * 加载资源角色信息
     */
    @PostConstruct
    private void loadDataSource() {

        resourceRoleList = this.roleDao.getResourceRoleList();
    }

    /**
     * 清空资源角色信息
     */
    public void clearDataSource() {

        resourceRoleList = null;
    }

    @Override
    public Collection<ConfigAttribute> getAttributes(Object object) throws IllegalArgumentException {
        // 修改资源角色关系后要重新加载
        if (CollectionUtil.isEmpty(resourceRoleList)) {
            this.loadDataSource();
        }
        FilterInvocation fi = (FilterInvocation) object;
        //获取用户请求方式
        String method = fi.getRequest().getMethod();
        //获取用户请求url
        String url = fi.getRequest().getRequestURI();
        //匹配url的工具
        AntPathMatcher antPathMatcher = new AntPathMatcher();

        for (ResourceRoleDTO resourceRole : resourceRoleList) {
            //对url和请求方式进行匹配
            if (antPathMatcher.match(resourceRole.getUrl(), url)
                    && resourceRole.getRequestMethod().equals(method)) {
                //匹配成功，获取拥有此链接访问权的角色列表
                List<String> roleIdList = resourceRole.getRoleList();
                if (CollectionUtil.isEmpty(roleIdList)) {
                    return SecurityConfig.createList("disable");
                }
                return SecurityConfig.createList(roleIdList.toArray(new String[]{}));
            }
        }
        return null;
    }

    @Override
    public Collection<ConfigAttribute> getAllConfigAttributes() {

        return null;
    }

    @Override
    public boolean supports(Class<?> clazz) {

        return FilterInvocation.class.isAssignableFrom(clazz);
    }
}
