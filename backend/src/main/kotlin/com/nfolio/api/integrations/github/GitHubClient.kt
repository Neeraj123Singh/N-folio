package com.nfolio.api.integrations.github

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.databind.ObjectMapper
import com.nfolio.api.config.NfolioProperties
import org.springframework.http.HttpHeaders
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient

@JsonIgnoreProperties(ignoreUnknown = true)
data class GitHubRepoSummary(
    val name: String,
    val fullName: String,
    val htmlUrl: String,
    val description: String?,
    val stargazersCount: Int?,
)

@Service
class GitHubClient(
    properties: NfolioProperties,
    private val objectMapper: ObjectMapper,
) {
    private val token = properties.github.token
    private val client = RestClient.builder()
        .baseUrl("https://api.github.com")
        .build()

    fun listUserRepos(username: String): List<GitHubRepoSummary> {
        if (token.isBlank()) {
            return emptyList()
        }
        val json = try {
            client.get()
                .uri("/users/{username}/repos?per_page=30&type=owner", username)
                .header(HttpHeaders.AUTHORIZATION, "Bearer $token")
                .header(HttpHeaders.ACCEPT, "application/vnd.github+json")
                .retrieve()
                .body(String::class.java) ?: "[]"
        } catch (_: Exception) {
            return emptyList()
        }
        val tree = objectMapper.readTree(json)
        if (!tree.isArray) return emptyList()
        return tree.mapNotNull { node ->
            try {
                GitHubRepoSummary(
                    name = node.get("name").asText(),
                    fullName = node.get("full_name").asText(),
                    htmlUrl = node.get("html_url").asText(),
                    description = node.get("description")?.asText(),
                    stargazersCount = node.get("stargazers_count")?.asInt(),
                )
            } catch (_: Exception) {
                null
            }
        }
    }
}
