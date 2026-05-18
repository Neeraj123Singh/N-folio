package com.nfolio.api.domain

import org.springframework.data.cassandra.core.mapping.Column
import org.springframework.data.cassandra.core.mapping.PrimaryKey
import org.springframework.data.cassandra.core.mapping.Table
import java.util.UUID

@Table("experiences")
class ExperienceEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("company")
    var company: String = "",
    @Column("title")
    var title: String = "",
    @Column("start_date")
    var startDate: String? = null,
    @Column("end_date")
    var endDate: String? = null,
    @Column("description")
    var description: String? = null,
    @Column("bullets")
    var bullets: MutableList<String> = mutableListOf(),
    @Column("sort_order")
    var sortOrder: Int = 0,
)

@Table("projects")
class ProjectEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("name")
    var name: String = "",
    @Column("slug")
    var slug: String = "",
    @Column("summary")
    var summary: String? = null,
    @Column("body")
    var body: String? = null,
    @Column("github_repo")
    var githubRepo: String? = null,
    @Column("demo_url")
    var demoUrl: String? = null,
    @Column("featured")
    var featured: Boolean = false,
    @Column("sort_order")
    var sortOrder: Int = 0,
)

@Table("skills")
class SkillEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("name")
    var name: String = "",
    @Column("category")
    var category: String? = null,
    @Column("proficiency")
    var proficiency: Int? = null,
    @Column("sort_order")
    var sortOrder: Int = 0,
)

@Table("oss_contributions")
class OpenSourceContributionEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("repo_name")
    var repoName: String = "",
    @Column("url")
    var url: String = "",
    @Column("description")
    var description: String? = null,
    @Column("sort_order")
    var sortOrder: Int = 0,
)

@Table("services")
class ServiceEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("name")
    var name: String = "",
    @Column("slug")
    var slug: String = "",
    @Column("summary")
    var summary: String? = null,
    @Column("description")
    var description: String? = null,
    @Column("sort_order")
    var sortOrder: Int = 0,
)

@Table("contact_messages")
class ContactMessageEntity(
    @PrimaryKey
    var id: UUID? = null,
    @Column("name")
    var name: String = "",
    @Column("email")
    var email: String = "",
    @Column("message")
    var message: String = "",
)
