package com.bai3.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Bắt buộc phải có để chạy được @PreAuthorize
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable phục vụ test API qua Postman dễ dàng hơn
                .authorizeHttpRequests(auth -> auth
                        // Các cấu hình login/register public tại đây...
                        .anyRequest().authenticated() // Các API còn lại bắt buộc đăng nhập
                );

        // Thêm filter xác thực JWT hoặc cấu hình FormLogin / BasicAuth của bạn ở đây...

        return http.build();
    }
}
