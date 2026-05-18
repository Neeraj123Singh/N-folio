package com.nfolio.api.web

import com.nfolio.api.domain.ExperienceEntity
import com.nfolio.api.domain.OpenSourceContributionEntity
import com.nfolio.api.domain.ProjectEntity
import com.nfolio.api.domain.ServiceEntity
import com.nfolio.api.domain.SkillEntity
import com.nfolio.api.web.dto.ExperienceDto
import com.nfolio.api.web.dto.OssDto
import com.nfolio.api.web.dto.ProjectDto
import com.nfolio.api.web.dto.ServiceDto
import com.nfolio.api.web.dto.SkillDto
import java.util.UUID

object PortfolioMapper {
    private fun uuidOrNull(raw: String?): UUID? =
        raw?.takeIf { it.isNotBlank() }?.let { UUID.fromString(it) }

    fun toDto(e: ExperienceEntity): ExperienceDto =
        ExperienceDto(
            id = e.id?.toString(),
            company = e.company,
            title = e.title,
            startDate = e.startDate,
            endDate = e.endDate,
            description = e.description,
            bullets = e.bullets.toList(),
            sortOrder = e.sortOrder,
        )

    fun apply(dto: ExperienceDto, entity: ExperienceEntity): ExperienceEntity {
        entity.id = uuidOrNull(dto.id) ?: entity.id
        entity.company = dto.company
        entity.title = dto.title
        entity.startDate = dto.startDate
        entity.endDate = dto.endDate
        entity.description = dto.description
        entity.bullets.clear()
        entity.bullets.addAll(dto.bullets)
        entity.sortOrder = dto.sortOrder
        return entity
    }

    fun toDto(p: ProjectEntity): ProjectDto =
        ProjectDto(
            id = p.id?.toString(),
            name = p.name,
            slug = p.slug,
            summary = p.summary,
            body = p.body,
            githubRepo = p.githubRepo,
            demoUrl = p.demoUrl,
            featured = p.featured,
            sortOrder = p.sortOrder,
        )

    fun apply(dto: ProjectDto, entity: ProjectEntity): ProjectEntity {
        entity.id = uuidOrNull(dto.id) ?: entity.id
        entity.name = dto.name
        entity.slug = dto.slug
        entity.summary = dto.summary
        entity.body = dto.body
        entity.githubRepo = dto.githubRepo
        entity.demoUrl = dto.demoUrl
        entity.featured = dto.featured
        entity.sortOrder = dto.sortOrder
        return entity
    }

    fun toDto(s: SkillEntity): SkillDto =
        SkillDto(
            id = s.id?.toString(),
            name = s.name,
            category = s.category,
            proficiency = s.proficiency,
            sortOrder = s.sortOrder,
        )

    fun apply(dto: SkillDto, entity: SkillEntity): SkillEntity {
        entity.id = uuidOrNull(dto.id) ?: entity.id
        entity.name = dto.name
        entity.category = dto.category
        entity.proficiency = dto.proficiency
        entity.sortOrder = dto.sortOrder
        return entity
    }

    fun toDto(o: OpenSourceContributionEntity): OssDto =
        OssDto(
            id = o.id?.toString(),
            repoName = o.repoName,
            url = o.url,
            description = o.description,
            sortOrder = o.sortOrder,
        )

    fun apply(dto: OssDto, entity: OpenSourceContributionEntity): OpenSourceContributionEntity {
        entity.id = uuidOrNull(dto.id) ?: entity.id
        entity.repoName = dto.repoName
        entity.url = dto.url
        entity.description = dto.description
        entity.sortOrder = dto.sortOrder
        return entity
    }

    fun toDto(s: ServiceEntity): ServiceDto =
        ServiceDto(
            id = s.id?.toString(),
            name = s.name,
            slug = s.slug,
            summary = s.summary,
            description = s.description,
            sortOrder = s.sortOrder,
        )

    fun apply(dto: ServiceDto, entity: ServiceEntity): ServiceEntity {
        entity.id = uuidOrNull(dto.id) ?: entity.id
        entity.name = dto.name
        entity.slug = dto.slug
        entity.summary = dto.summary
        entity.description = dto.description
        entity.sortOrder = dto.sortOrder
        return entity
    }
}
