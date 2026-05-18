package com.nfolio.api.web.admin

import com.nfolio.api.domain.ExperienceEntity
import com.nfolio.api.domain.OpenSourceContributionEntity
import com.nfolio.api.domain.ProjectEntity
import com.nfolio.api.domain.ServiceEntity
import com.nfolio.api.domain.SkillEntity
import com.nfolio.api.repo.ExperienceRepository
import com.nfolio.api.repo.OpenSourceRepository
import com.nfolio.api.repo.ProjectRepository
import com.nfolio.api.repo.ServiceRepository
import com.nfolio.api.repo.SkillRepository
import com.nfolio.api.repo.findAllSorted
import com.nfolio.api.web.PortfolioMapper
import com.nfolio.api.web.dto.ExperienceDto
import com.nfolio.api.web.dto.OssDto
import com.nfolio.api.web.dto.ProjectDto
import com.nfolio.api.web.dto.ServiceDto
import com.nfolio.api.web.dto.SkillDto
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/admin")
class AdminPortfolioController(
    private val experienceRepository: ExperienceRepository,
    private val projectRepository: ProjectRepository,
    private val skillRepository: SkillRepository,
    private val openSourceRepository: OpenSourceRepository,
    private val serviceRepository: ServiceRepository,
) {
    private fun parseId(raw: String): UUID? =
        try {
            UUID.fromString(raw)
        } catch (_: IllegalArgumentException) {
            null
        }

    // --- Experience ---
    @GetMapping("/experiences")
    fun listExp() = experienceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @PostMapping("/experiences")
    fun createExp(@Valid @RequestBody dto: ExperienceDto): ExperienceDto {
        val entity = PortfolioMapper.apply(dto, ExperienceEntity())
        if (entity.id == null) {
            entity.id = UUID.randomUUID()
        }
        val saved = experienceRepository.save(entity)
        return PortfolioMapper.toDto(saved)
    }

    @PutMapping("/experiences/{id}")
    fun updateExp(@PathVariable id: String, @Valid @RequestBody dto: ExperienceDto): ResponseEntity<ExperienceDto> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        val entity = experienceRepository.findById(uuid).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(PortfolioMapper.apply(dto, entity).let { experienceRepository.save(it) }))
    }

    @DeleteMapping("/experiences/{id}")
    fun deleteExp(@PathVariable id: String): ResponseEntity<Void> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        if (!experienceRepository.existsById(uuid)) return ResponseEntity.notFound().build()
        experienceRepository.deleteById(uuid)
        return ResponseEntity.noContent().build()
    }

    // --- Projects ---
    @GetMapping("/projects")
    fun listProj() = projectRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @PostMapping("/projects")
    fun createProj(@Valid @RequestBody dto: ProjectDto): ProjectDto {
        val entity = PortfolioMapper.apply(dto, ProjectEntity())
        if (entity.id == null) {
            entity.id = UUID.randomUUID()
        }
        val saved = projectRepository.save(entity)
        return PortfolioMapper.toDto(saved)
    }

    @PutMapping("/projects/{id}")
    fun updateProj(@PathVariable id: String, @Valid @RequestBody dto: ProjectDto): ResponseEntity<ProjectDto> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        val entity = projectRepository.findById(uuid).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(PortfolioMapper.apply(dto, entity).let { projectRepository.save(it) }))
    }

    @DeleteMapping("/projects/{id}")
    fun deleteProj(@PathVariable id: String): ResponseEntity<Void> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        if (!projectRepository.existsById(uuid)) return ResponseEntity.notFound().build()
        projectRepository.deleteById(uuid)
        return ResponseEntity.noContent().build()
    }

    // --- Skills ---
    @GetMapping("/skills")
    fun listSkills() = skillRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @PostMapping("/skills")
    fun createSkill(@Valid @RequestBody dto: SkillDto): SkillDto {
        val entity = PortfolioMapper.apply(dto, SkillEntity())
        if (entity.id == null) {
            entity.id = UUID.randomUUID()
        }
        val saved = skillRepository.save(entity)
        return PortfolioMapper.toDto(saved)
    }

    @PutMapping("/skills/{id}")
    fun updateSkill(@PathVariable id: String, @Valid @RequestBody dto: SkillDto): ResponseEntity<SkillDto> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        val entity = skillRepository.findById(uuid).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(PortfolioMapper.apply(dto, entity).let { skillRepository.save(it) }))
    }

    @DeleteMapping("/skills/{id}")
    fun deleteSkill(@PathVariable id: String): ResponseEntity<Void> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        if (!skillRepository.existsById(uuid)) return ResponseEntity.notFound().build()
        skillRepository.deleteById(uuid)
        return ResponseEntity.noContent().build()
    }

    // --- OSS ---
    @GetMapping("/oss")
    fun listOss() = openSourceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @PostMapping("/oss")
    fun createOss(@Valid @RequestBody dto: OssDto): OssDto {
        val entity = PortfolioMapper.apply(dto, OpenSourceContributionEntity())
        if (entity.id == null) {
            entity.id = UUID.randomUUID()
        }
        val saved = openSourceRepository.save(entity)
        return PortfolioMapper.toDto(saved)
    }

    @PutMapping("/oss/{id}")
    fun updateOss(@PathVariable id: String, @Valid @RequestBody dto: OssDto): ResponseEntity<OssDto> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        val entity = openSourceRepository.findById(uuid).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(PortfolioMapper.apply(dto, entity).let { openSourceRepository.save(it) }))
    }

    @DeleteMapping("/oss/{id}")
    fun deleteOss(@PathVariable id: String): ResponseEntity<Void> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        if (!openSourceRepository.existsById(uuid)) return ResponseEntity.notFound().build()
        openSourceRepository.deleteById(uuid)
        return ResponseEntity.noContent().build()
    }

    // --- Services ---
    @GetMapping("/services")
    fun listServices() = serviceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @PostMapping("/services")
    fun createService(@Valid @RequestBody dto: ServiceDto): ServiceDto {
        val entity = PortfolioMapper.apply(dto, ServiceEntity())
        if (entity.id == null) {
            entity.id = UUID.randomUUID()
        }
        val saved = serviceRepository.save(entity)
        return PortfolioMapper.toDto(saved)
    }

    @PutMapping("/services/{id}")
    fun updateService(@PathVariable id: String, @Valid @RequestBody dto: ServiceDto): ResponseEntity<ServiceDto> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        val entity = serviceRepository.findById(uuid).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(PortfolioMapper.apply(dto, entity).let { serviceRepository.save(it) }))
    }

    @DeleteMapping("/services/{id}")
    fun deleteService(@PathVariable id: String): ResponseEntity<Void> {
        val uuid = parseId(id) ?: return ResponseEntity.badRequest().build()
        if (!serviceRepository.existsById(uuid)) return ResponseEntity.notFound().build()
        serviceRepository.deleteById(uuid)
        return ResponseEntity.noContent().build()
    }
}
