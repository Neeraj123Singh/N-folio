package com.nfolio.api.web.auth

import com.nfolio.api.config.NfolioProperties
import com.nfolio.api.security.JwtService
import com.nfolio.api.web.dto.LoginRequest
import com.nfolio.api.web.dto.LoginResponse
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.AuthenticationException
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val jwtService: JwtService,
    private val nfolioProperties: NfolioProperties,
) {
    @PostMapping("/login")
    fun login(@Valid @RequestBody body: LoginRequest): ResponseEntity<LoginResponse> {
        return try {
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(body.username, body.password),
            )
            val token = jwtService.createToken(body.username)
            ResponseEntity.ok(
                LoginResponse(token = token, expiresInMs = nfolioProperties.jwt.expirationMs),
            )
        } catch (_: AuthenticationException) {
            ResponseEntity.status(401).build()
        }
    }
}
