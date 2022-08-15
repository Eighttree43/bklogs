package com.eighttree.common.config;


import com.eighttree.common.handler.AccessDeniedHandlerImpl;
import com.eighttree.common.handler.AuthenticationEntryPointImpl;
import com.eighttree.common.handler.AuthenticationFailHandlerImpl;
import com.eighttree.common.handler.AuthenticationSuccessHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

/**
 * 权限认证
 *
 * @author Eighttree
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig implements WebMvcConfigurer {
    @Resource
    AuthenticationSuccessHandlerImpl authenticationSuccessHandler;
    @Resource
    AuthenticationFailHandlerImpl authenticationFailureHandler;
    @Resource
    AuthenticationEntryPointImpl authenticationEntryPoint;
    @Resource
    AccessDeniedHandlerImpl accessDeniedHandler;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                //表单登录
                .formLogin()
                //指定登录路径
                .loginProcessingUrl("/login")
                //登录成功后操作
                .successHandler(authenticationSuccessHandler)
                //登录失败后操作
                .failureHandler(authenticationFailureHandler)
                .and()
                //授权配置
                .authorizeRequests()
                //所有请求
                .anyRequest()
                //所有资源
                .authenticated()
                .and()
                //关闭跨站请求伪造攻击拦截
                .csrf().disable().exceptionHandling()
                //未登录处理
                .authenticationEntryPoint(authenticationEntryPoint)
                //权限不足处理
                .accessDeniedHandler(accessDeniedHandler)
                .and()
                .build();
    }
}
