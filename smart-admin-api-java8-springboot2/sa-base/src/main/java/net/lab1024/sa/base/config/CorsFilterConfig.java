package net.lab1024.sa.base.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域配置
 *
 * @Author 1024创新实验室: 罗伊
 * @Date 2021/11/15 20:38
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@Configuration
@Conditional(SystemEnvironmentConfig.class)
public class CorsFilterConfig {

    @Value("${access-control-allow-origin}")
    private String accessControlAllowOrigin;
    
    /**
     * 跨域配置
     */
    @Bean
    public CorsFilter corsFilter () {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        // 设置访问源地址（支持逗号分隔的多个来源）
        boolean wildcardOrigin = false;
        for (String origin : accessControlAllowOrigin.split(",")) {
            String trimmedOrigin = origin.trim();
            if (trimmedOrigin.isEmpty()) {
                continue;
            }
            if ("*".equals(trimmedOrigin)) {
                wildcardOrigin = true;
            }
            config.addAllowedOriginPattern(trimmedOrigin);
        }
        // 通配符来源与携带凭证不能同时开启，否则任意站点均可携带凭证发起跨域请求
        config.setAllowCredentials(!wildcardOrigin);
        // 设置访问源请求头
        config.addAllowedHeader("*");
        // 设置访问源请求方法
        config.addAllowedMethod("*");
        // 对接口配置跨域设置
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}