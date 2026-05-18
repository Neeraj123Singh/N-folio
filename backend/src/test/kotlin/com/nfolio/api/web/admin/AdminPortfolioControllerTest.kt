package com.nfolio.api.web.admin

import com.nfolio.api.security.JwtService
import com.nfolio.api.support.AbstractCassandraIntegrationTest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post

@AutoConfigureMockMvc
class AdminPortfolioControllerTest(
    @Autowired private val mockMvc: MockMvc,
    @Autowired private val jwtService: JwtService,
) : AbstractCassandraIntegrationTest() {
    private fun bearer(): String = "Bearer ${jwtService.createToken("admin")}"

    @Test
    fun `admin create skill requires auth`() {
        mockMvc.post("/api/admin/skills") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"id":null,"name":"Kotlin","category":"Lang","proficiency":5,"sortOrder":1}"""
        }.andExpect {
            status { isUnauthorized() }
        }
    }

    @Test
    fun `admin create skill with jwt`() {
        mockMvc.post("/api/admin/skills") {
            contentType = MediaType.APPLICATION_JSON
            header("Authorization", bearer())
            content = """{"id":null,"name":"Kotlin","category":"Lang","proficiency":5,"sortOrder":1}"""
        }.andExpect {
            status { isOk() }
            jsonPath("$.name") { value("Kotlin") }
        }
    }
}
