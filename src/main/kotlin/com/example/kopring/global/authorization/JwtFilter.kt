package com.example.kopring.global.authorization

import io.jsonwebtoken.Jwts
import jakarta.servlet.Filter
import jakarta.servlet.FilterChain
import jakarta.servlet.ServletRequest
import jakarta.servlet.ServletResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletRequestWrapper
import jakarta.servlet.http.HttpServletResponse
import org.springframework.util.AntPathMatcher
import java.util.logging.LogRecord
import kotlin.toString

class JwtFilter : Filter {

    private val pathMatcher = AntPathMatcher()

    private val excludePatterns = listOf(
        "/user/register", "/user/login"
    )



    override fun doFilter(
        request: ServletRequest?,
        response: ServletResponse?,
        chain: FilterChain?
    ) {
        val httpReq = request as HttpServletRequest
        val httpRes = response as HttpServletResponse
        val uri = httpReq.requestURI

        if (excludePatterns.any { pattern -> pathMatcher.match(pattern, uri) }) {
            chain?.doFilter(request, response)
            return
        }

        val authHeader = httpReq.getHeader("Authorization")
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            httpRes.sendError(HttpServletResponse.SC_UNAUTHORIZED, "토큰이 없습니다")
            return
        }

        val token = authHeader.removePrefix("Bearer ").trim()
        try {
            val claims = Jwts.parserBuilder()
                .setSigningKey(JwtConfig.secretKey)
                .build()
                .parseClaimsJws(token)
                .body

            val subject = claims.subject?.toLongOrNull()
            if (subject == null) {
                httpRes.sendError(HttpServletResponse.SC_UNAUTHORIZED, "유효하지 않은 토큰")
                return
            }

            val wrapper = object : HttpServletRequestWrapper(httpReq) {
                override fun getHeader(name: String?): String? {
                    return if (name == "X-USER-ID") subject.toString() else super.getHeader(name)
                }
            }

            chain?.doFilter(wrapper, response)

        } catch (e: Exception) {
            httpRes.sendError(HttpServletResponse.SC_UNAUTHORIZED, "유효하지 않은 토큰")
            return
        }

    }
}