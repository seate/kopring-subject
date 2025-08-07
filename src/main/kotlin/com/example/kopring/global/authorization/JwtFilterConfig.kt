package com.example.kopring.global.authorization

import org.springframework.boot.web.servlet.FilterRegistrationBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class JwtFilterConfig {

    @Bean
    fun jwtFilter(): FilterRegistrationBean<JwtFilter> {
        val registration = FilterRegistrationBean<JwtFilter>()
        registration.filter = JwtFilter()
        registration.addUrlPatterns("/*")        // JWT 검증이 필요한 URL 패턴
        registration.order = 1                       // 필터 체인에서 순서 지정 (낮을수록 먼저 실행)
        return registration
    }
}