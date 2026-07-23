package com.xjx.personmis;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 人员管理系统应用启动类
 * 包含SpringBoot应用启动配置、MyBatis Mapper扫描、跨域配置
 */
@SpringBootApplication
@MapperScan(basePackages = {"com.xjx.personmis.repository"})
public class PersonmisApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonmisApplication.class, args);
    }

    /**
     * 配置跨域参数
     * @return CorsConfiguration 跨域配置对象
     */
    private CorsConfiguration corsConfig() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();

        // 允许所有域名进行跨域请求
        corsConfiguration.addAllowedOrigin("*");
        // 允许所有请求头
        corsConfiguration.addAllowedHeader("*");
        // 允许所有HTTP请求方法（GET/POST/PUT/DELETE等）
        corsConfiguration.addAllowedMethod("*");
        // 预检请求的有效期，单位：秒（3600秒 = 1小时）
        corsConfiguration.setMaxAge(3600L);

        return corsConfiguration;
    }

    /**
     * 注册跨域过滤器
     * @return CorsFilter 跨域过滤器
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径应用跨域配置
        source.registerCorsConfiguration("/**", corsConfig());
        return new CorsFilter(source);
    }
}