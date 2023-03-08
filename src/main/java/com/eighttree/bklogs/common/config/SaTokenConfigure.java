package com.eighttree.bklogs.common.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import com.eighttree.bklogs.auth.service.LoginService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

/**
 * SaTokenConfigure 类
 *
 * @author Eighttree
 * @since 2023/2/13 17:30
 */
@Configuration
public class SaTokenConfigure implements WebMvcConfigurer {
    @Resource
    LoginService loginService;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor(handle -> loginService.isLogin())).addPathPatterns("/**")
                //排除接口
                .excludePathPatterns("/swagger-ui/**")
                .excludePathPatterns("/swagger-resources/**")
                .excludePathPatterns("/v2/api-docs/**")
                .excludePathPatterns("/openApi/**");
    }
}
