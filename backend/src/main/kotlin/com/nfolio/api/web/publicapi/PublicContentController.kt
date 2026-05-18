package com.nfolio.api.web.publicapi

import com.nfolio.api.integrations.github.GitHubClient
import com.nfolio.api.repo.ContactRepository
import com.nfolio.api.repo.ExperienceRepository
import com.nfolio.api.repo.OpenSourceRepository
import com.nfolio.api.repo.ProjectRepository
import com.nfolio.api.repo.ServiceRepository
import com.nfolio.api.repo.SkillRepository
import com.nfolio.api.repo.findAllSorted
import com.nfolio.api.repo.findSingleBySlug
import com.nfolio.api.service.GamificationService
import com.nfolio.api.domain.ContactMessageEntity
import com.nfolio.api.web.PortfolioMapper
import com.nfolio.api.web.dto.ContactRequest
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/public")
class PublicContentController(
    private val experienceRepository: ExperienceRepository,
    private val projectRepository: ProjectRepository,
    private val skillRepository: SkillRepository,
    private val openSourceRepository: OpenSourceRepository,
    private val serviceRepository: ServiceRepository,
    private val contactRepository: ContactRepository,
    private val gamificationService: GamificationService,
    private val gitHubClient: GitHubClient,
) {
    @GetMapping("/experience")
    fun experience() =
        experienceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @GetMapping("/experience/gamified")
    fun gamified() =
        gamificationService.buildTree(experienceRepository.findAllSorted())

    @GetMapping("/projects")
    fun projects() =
        projectRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @GetMapping("/projects/{slug}")
    fun project(@PathVariable slug: String): ResponseEntity<Any> {
        val p = projectRepository.findSingleBySlug(slug) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(p))
    }

    @GetMapping("/skills")
    fun skills() =
        skillRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @GetMapping("/oss")
    fun oss() =
        openSourceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @GetMapping("/services")
    fun services() =
        serviceRepository.findAllSorted().map { PortfolioMapper.toDto(it) }

    @GetMapping("/services/{slug}")
    fun service(@PathVariable slug: String): ResponseEntity<Any> {
        val s = serviceRepository.findSingleBySlug(slug) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(PortfolioMapper.toDto(s))
    }

    @GetMapping("/github/{username}/repos")
    fun githubRepos(@PathVariable username: String) = gitHubClient.listUserRepos(username)

    @PostMapping("/contact")
    fun contact(@Valid @RequestBody body: ContactRequest): ResponseEntity<Map<String, Any?>> {
        contactRepository.save(
            ContactMessageEntity(
                id = UUID.randomUUID(),
                name = body.name,
                email = body.email,
                message = body.message,
            ),
        )
        return ResponseEntity.accepted().body(mapOf("ok" to true))
    }
}
