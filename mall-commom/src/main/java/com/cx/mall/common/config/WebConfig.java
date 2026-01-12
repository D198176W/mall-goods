package com.cx.mall.common.config;

import com.cx.mall.common.interceptor.AuthorizationInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@Slf4j
public class WebConfig implements WebMvcConfigurer {
    /**
     * 注册拦截器，可以注册多个拦截器
     * @param registry
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthorizationInterceptor())
                .addPathPatterns("/**") // 拦截所有地址
                // 排除拦截：将商品的商品、品牌、分类全部放行
              //  .excludePathPatterns("/login","/user/register");
                .excludePathPatterns("/login","/user/register","/goods/**");

    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        log.info("跨域配置成功");
        registry.addMapping("/**") // 所有接口
                .allowCredentials(true) // 是否发送 Cookie
                .allowedOriginPatterns("*") // 支持域
                .allowedMethods(new String[]{"GET", "POST", "PUT", "DELETE","OPTION"}) // 支持 方法
                .allowedHeaders("*")
                .exposedHeaders("*");
    }
}
