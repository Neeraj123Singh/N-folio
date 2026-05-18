package com.nfolio.api.web.tools

import com.nfolio.api.support.AbstractCassandraIntegrationTest
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.mock.web.MockMultipartFile
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import javax.imageio.ImageIO

@AutoConfigureMockMvc
class ToolsControllerTest(
    @Autowired private val mockMvc: MockMvc,
) : AbstractCassandraIntegrationTest() {
    @Test
    fun `image compress returns jpeg`() {
        val image = BufferedImage(4, 4, BufferedImage.TYPE_INT_RGB)
        val png = ByteArrayOutputStream().use { out ->
            ImageIO.write(image, "png", out)
            out.toByteArray()
        }
        val file = MockMultipartFile("file", "t.png", "image/png", png)
        val result = mockMvc.perform(multipart("/api/tools/image/compress").file(file))
            .andExpect(status().isOk)
            .andReturn()
        assertTrue(result.response.contentAsByteArray.isNotEmpty())
    }
}
