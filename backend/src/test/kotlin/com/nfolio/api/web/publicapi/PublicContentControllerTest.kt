package com.nfolio.api.web.publicapi

import com.nfolio.api.support.AbstractCassandraIntegrationTest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@AutoConfigureMockMvc
class PublicContentControllerTest(
    @Autowired private val mockMvc: MockMvc,
) : AbstractCassandraIntegrationTest() {
    @Test
    fun `projects list is public`() {
        mockMvc.get("/api/public/projects").andExpect {
            status { isOk() }
        }
    }

    @Test
    fun `contact accepts valid payload`() {
        mockMvc.post("/api/public/contact") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"name":"A","email":"a@b.co","message":"Hello"}"""
        }.andExpect {
            status { isAccepted() }
        }
    }
}
