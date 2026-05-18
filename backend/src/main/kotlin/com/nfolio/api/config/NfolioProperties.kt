package com.nfolio.api.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "nfolio")
data class NfolioProperties(
    val jwt: Jwt = Jwt(),
    val admin: Admin = Admin(),
    val cors: Cors = Cors(),
    val github: Github = Github(),
) {
    data class Jwt(
        val secret: String = "",
        val expirationMs: Long = 86_400_000,
    )

    data class Admin(
        val username: String = "admin",
        val password: String = "changeme",
    )

    data class Cors(
        val allowedOrigins: String = "http://localhost:4200",
    )

    data class Github(
        val token: String = "",
    )
}
