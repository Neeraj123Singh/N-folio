package com.nfolio.api.security

import com.nfolio.api.config.NfolioProperties
import io.jsonwebtoken.ExpiredJwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.util.Date
import javax.crypto.SecretKey

@Service
class JwtService(
    private val properties: NfolioProperties,
) {
    private val key: SecretKey by lazy {
        Keys.hmacShaKeyFor(properties.jwt.secret.toByteArray(StandardCharsets.UTF_8))
    }

    fun createToken(subject: String): String {
        val now = Date()
        val exp = Date(now.time + properties.jwt.expirationMs)
        return Jwts.builder()
            .subject(subject)
            .issuedAt(now)
            .expiration(exp)
            .signWith(key)
            .compact()
    }

    fun parseSubject(token: String): String? {
        return try {
            Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .payload
                .subject
        } catch (_: ExpiredJwtException) {
            null
        } catch (_: Exception) {
            null
        }
    }
}
