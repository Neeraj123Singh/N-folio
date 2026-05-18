package com.nfolio.api

import com.nfolio.api.config.NfolioProperties
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.data.cassandra.repository.config.EnableCassandraRepositories

@SpringBootApplication
@EnableConfigurationProperties(NfolioProperties::class)
@EnableCassandraRepositories(basePackages = ["com.nfolio.api.repo"])
class NfolioApplication

fun main(args: Array<String>) {
    runApplication<NfolioApplication>(*args)
}
