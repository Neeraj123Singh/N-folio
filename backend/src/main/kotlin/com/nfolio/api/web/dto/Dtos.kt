package com.nfolio.api.web.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class LoginRequest(
    @field:NotBlank val username: String,
    @field:NotBlank val password: String,
)

data class LoginResponse(
    val token: String,
    val expiresInMs: Long,
)

data class ContactRequest(
    @field:NotBlank val name: String,
    @field:NotBlank @field:Email val email: String,
    @field:NotBlank val message: String,
)

data class ExperienceDto(
    val id: String?,
    @field:NotBlank val company: String,
    @field:NotBlank val title: String,
    val startDate: String?,
    val endDate: String?,
    val description: String?,
    val bullets: List<String>,
    val sortOrder: Int,
)

data class ProjectDto(
    val id: String?,
    @field:NotBlank val name: String,
    @field:NotBlank val slug: String,
    val summary: String?,
    val body: String?,
    val githubRepo: String?,
    val demoUrl: String?,
    val featured: Boolean,
    val sortOrder: Int,
)

data class SkillDto(
    val id: String?,
    @field:NotBlank val name: String,
    val category: String?,
    val proficiency: Int?,
    val sortOrder: Int,
)

data class OssDto(
    val id: String?,
    @field:NotBlank val repoName: String,
    @field:NotBlank val url: String,
    val description: String?,
    val sortOrder: Int,
)

data class ServiceDto(
    val id: String?,
    @field:NotBlank val name: String,
    @field:NotBlank val slug: String,
    val summary: String?,
    val description: String?,
    val sortOrder: Int,
)

data class GamifiedExperienceNodeDto(
    val id: String,
    val title: String,
    val subtitle: String?,
    val xpReward: Int,
    val unlocked: Boolean,
    val children: List<GamifiedExperienceNodeDto>,
)
