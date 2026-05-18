package com.nfolio.api.repo

import com.nfolio.api.domain.ContactMessageEntity
import com.nfolio.api.domain.ExperienceEntity
import com.nfolio.api.domain.OpenSourceContributionEntity
import com.nfolio.api.domain.ProjectEntity
import com.nfolio.api.domain.ServiceEntity
import com.nfolio.api.domain.SkillEntity
import org.springframework.data.cassandra.repository.AllowFiltering
import org.springframework.data.cassandra.repository.CassandraRepository
import java.util.UUID

interface ExperienceRepository : CassandraRepository<ExperienceEntity, UUID>

interface ProjectRepository : CassandraRepository<ProjectEntity, UUID> {
    @AllowFiltering
    fun findBySlug(slug: String): List<ProjectEntity>
}

interface SkillRepository : CassandraRepository<SkillEntity, UUID>

interface OpenSourceRepository : CassandraRepository<OpenSourceContributionEntity, UUID>

interface ServiceRepository : CassandraRepository<ServiceEntity, UUID> {
    @AllowFiltering
    fun findBySlug(slug: String): List<ServiceEntity>
}

interface ContactRepository : CassandraRepository<ContactMessageEntity, UUID>

fun ExperienceRepository.findAllSorted(): List<ExperienceEntity> =
    findAll().sortedBy { it.sortOrder }

fun ProjectRepository.findAllSorted(): List<ProjectEntity> =
    findAll().sortedBy { it.sortOrder }

fun SkillRepository.findAllSorted(): List<SkillEntity> =
    findAll().sortedBy { it.sortOrder }

fun OpenSourceRepository.findAllSorted(): List<OpenSourceContributionEntity> =
    findAll().sortedBy { it.sortOrder }

fun ServiceRepository.findAllSorted(): List<ServiceEntity> =
    findAll().sortedBy { it.sortOrder }

fun ProjectRepository.findSingleBySlug(slug: String): ProjectEntity? =
    findBySlug(slug).firstOrNull()

fun ServiceRepository.findSingleBySlug(slug: String): ServiceEntity? =
    findBySlug(slug).firstOrNull()
