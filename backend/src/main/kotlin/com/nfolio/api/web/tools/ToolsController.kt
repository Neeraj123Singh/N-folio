package com.nfolio.api.web.tools

import net.coobird.thumbnailator.Thumbnails
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile
import java.io.ByteArrayOutputStream

@RestController
@RequestMapping("/api/tools")
class ToolsController {
    /**
     * Compress an image to JPEG (quality 0.75). Additional formats supported by ImageIO may work.
     */
    @PostMapping("/image/compress", consumes = [MediaType.MULTIPART_FORM_DATA_VALUE])
    fun compressImage(@RequestParam("file") file: MultipartFile): ResponseEntity<ByteArray> {
        if (file.isEmpty) {
            return ResponseEntity.badRequest().build()
        }
        val out = ByteArrayOutputStream()
        Thumbnails.of(file.inputStream)
            .scale(1.0)
            .outputQuality(0.75)
            .outputFormat("jpg")
            .toOutputStream(out)
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"compressed.jpg\"")
            .contentType(MediaType.IMAGE_JPEG)
            .body(out.toByteArray())
    }

    /**
     * Placeholder for DOC→PDF pipeline (e.g., LibreOffice headless or managed conversion service).
     */
    @PostMapping("/document/doc-to-pdf", consumes = [MediaType.MULTIPART_FORM_DATA_VALUE])
    fun docToPdf(@RequestParam("file") file: MultipartFile): ResponseEntity<Map<String, String?>> {
        return ResponseEntity.status(501).body(
            mapOf("error" to "not_implemented", "hint" to "Wire a conversion worker or external API."),
        )
    }

    /**
     * Placeholder for PDF→DOC extraction / conversion.
     */
    @PostMapping("/document/pdf-to-doc", consumes = [MediaType.MULTIPART_FORM_DATA_VALUE])
    fun pdfToDoc(@RequestParam("file") file: MultipartFile): ResponseEntity<Map<String, String?>> {
        return ResponseEntity.status(501).body(
            mapOf("error" to "not_implemented", "hint" to "Wire PDF parsing and optional OOXML export."),
        )
    }
}
