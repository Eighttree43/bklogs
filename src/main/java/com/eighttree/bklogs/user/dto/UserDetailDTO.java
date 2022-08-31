package com.eighttree.bklogs.user.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 登录用户实体
 *
 * @author Eighttree
 */
@Data
@JsonIgnoreProperties({"enabled","accountNonExpired", "accountNonLocked", "credentialsNonExpired", "authorities"})
public class UserDetailDTO implements UserDetails {
    /**
     * 账户id
     */
    private String id;
    /**
     * 用户详情id
     */
    private String userInfoId;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码
     */
    private String password;
    /**
     * 用户角色
     */
    private List<String> roleList;

    /**
     * 返回授予用户的权限
     *
     * @return 权限
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roleList.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toSet());
    }

    /**
     * 指示账户是否已过期
     *
     * @return true-未过期 false-已过期
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * 指示账户是否被锁定
     *
     * @return true-未锁定 false-已锁定
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 指示账户的密码是否已过期
     *
     * @return true-未过期 false-已过期
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 指示用户是启用还是禁用。
     *
     * @return true-启用 false-禁用
     */
    @Override
    public boolean isEnabled() {
        return true;
    }
}
