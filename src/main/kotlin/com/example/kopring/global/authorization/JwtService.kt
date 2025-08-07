package com.example.kopring.global.authorization

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import org.springframework.stereotype.Service
import java.security.Key
import java.util.Base64
import java.util.Date
import javax.crypto.spec.SecretKeySpec

@Service
class JwtService {

    val secretKey: Key = SecretKeySpec(Base64.getDecoder().decode(JwtConfig.secretKey), SignatureAlgorithm.HS256.jcaName)

    fun generateToken(id: Long): String {
        val now = Date()
        val expiration = Date(now.time + 1000 * 60 * 60) // 1시간 유효

        return Jwts.builder()
            .setSubject(id.toString())
            .setIssuedAt(now)
            .setExpiration(expiration)
            .signWith(secretKey)
            .compact()
    }
}