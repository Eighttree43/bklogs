package com.eighttree.bklogs.common.config;


import com.eighttree.bklogs.common.handler.AccessDecisionManagerImpl;
import com.eighttree.bklogs.common.handler.AccessDeniedHandlerImpl;
import com.eighttree.bklogs.common.handler.AdminUsernamePasswordCaptchaAuthenticationFilter;
import com.eighttree.bklogs.common.handler.AuthenticationEntryPointImpl;
import com.eighttree.bklogs.common.handler.AuthenticationFailHandlerImpl;
import com.eighttree.bklogs.common.handler.AuthenticationSuccessHandlerImpl;
import com.eighttree.bklogs.common.handler.FilterInvocationSecurityMetadataSourceImpl;
import com.eighttree.bklogs.common.handler.JwtAuthenticationTokenFilter;
import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.AccessDecisionManager;
import org.springframework.security.config.annotation.ObjectPostProcessor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.annotation.Resource;
import javax.servlet.Filter;

/**
 * 权限认证
 *
 * @author Eighttree
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    @Resource
    AuthenticationSuccessHandlerImpl authenticationSuccessHandler;
    @Resource
    AuthenticationFailHandlerImpl authenticationFailureHandler;
    @Resource
    AuthenticationEntryPointImpl authenticationEntryPoint;
    @Resource
    AccessDeniedHandlerImpl accessDeniedHandler;
    @Resource
    JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;
    @Resource
    RedisService redisService;

    @Bean
    public FilterInvocationSecurityMetadataSource securityMetadataSource() {
        return new FilterInvocationSecurityMetadataSourceImpl();
    }

    @Bean
    public AccessDecisionManager accessDecisionManager() {
        return new AccessDecisionManagerImpl();
    }

    /**
     * 密码加密
     *
     * @return 加密方式
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    protected void configure(HttpSecurity http) throws Exception {
        //添加过滤器
        http
                .addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(loginFilter(), UsernamePasswordAuthenticationFilter.class)
        ;
        http
                //授权配置
                .authorizeRequests().withObjectPostProcessor(new ObjectPostProcessor<FilterSecurityInterceptor>() {
                    @Override
                    public <O extends FilterSecurityInterceptor> O postProcess(O object) {
                        object.setSecurityMetadataSource(securityMetadataSource());
                        object.setAccessDecisionManager(accessDecisionManager());
                        return object;
                    }
                })
                //所有请求
                .anyRequest().permitAll().and()
                //关闭跨站请求伪造攻击拦截
                .csrf().disable().exceptionHandling()
                //未登录处理
                .authenticationEntryPoint(authenticationEntryPoint)
                //权限不足处理
                .accessDeniedHandler(accessDeniedHandler)
                .and()
                //设置不需要session
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    }

    /**
     * 自定义登录过滤器
     */
    private Filter loginFilter() throws Exception {
        AdminUsernamePasswordCaptchaAuthenticationFilter filter = new AdminUsernamePasswordCaptchaAuthenticationFilter();
        filter.setAuthenticationSuccessHandler(authenticationSuccessHandler);
        filter.setAuthenticationFailureHandler(authenticationFailureHandler);
        filter.setAuthenticationManager(authenticationManager());
        filter.setFilterProcessesUrl("/login/login");
        filter.setFilterProcessesUrl("/login/login");
        filter.setRedisService(redisService);
        return filter;
    }
}
