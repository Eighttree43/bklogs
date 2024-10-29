package com.eighttree.bklogs.common.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaHttpMethod;
import cn.dev33.satoken.router.SaRouter;
import com.eighttree.bklogs.auth.service.LoginService;
import com.eighttree.bklogs.auth.service.UserAuthenticationService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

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
    @Resource
    UserAuthenticationService userAuthenticationService;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor(handle ->
                        SaRouter.match("/**")
                                .notMatch(SaHttpMethod.OPTIONS)
                                .notMatch(excludePath())
                                //登录鉴权
                                .check(f -> loginService.isLogin())
                                //权限验证
                                .check(f -> userAuthenticationService.hasAuthentication())
                ))
                .addPathPatterns("/**");
    }

    /**
     * 鉴权排除接口
     *
     * @return 接口
     */
    private List<String> excludePath() {
        return Arrays.asList("/swagger-ui/**", "/swagger-resources/**", "/v2/api-docs/**", "/openApi/**", "/api/dome/authorize/**", "/api/dome/token/**","/api/sudokuNotes/**");
    }

}
