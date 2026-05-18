package com.nfolio.api.service

import com.nfolio.api.domain.ExperienceEntity
import com.nfolio.api.web.dto.GamifiedExperienceNodeDto
import org.springframework.stereotype.Service

@Service
class GamificationService {
    fun buildTree(experiences: List<ExperienceEntity>): List<GamifiedExperienceNodeDto> {
        return experiences.mapIndexed { index, e ->
            val key = e.id?.toString() ?: "idx-$index"
            GamifiedExperienceNodeDto(
                id = "exp-$key",
                title = e.title,
                subtitle = e.company,
                xpReward = 100 + index * 25,
                unlocked = true,
                children = e.bullets.mapIndexed { bi, bullet ->
                    GamifiedExperienceNodeDto(
                        id = "exp-$key-b$bi",
                        title = bullet,
                        subtitle = null,
                        xpReward = 10,
                        unlocked = true,
                        children = emptyList(),
                    )
                },
            )
        }
    }
}
