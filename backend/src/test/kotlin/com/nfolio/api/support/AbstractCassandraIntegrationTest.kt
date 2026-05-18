package com.nfolio.api.support

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.CassandraContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.utility.DockerImageName
import java.time.Duration

@SpringBootTest
@Testcontainers(disabledWithoutDocker = true)
abstract class AbstractCassandraIntegrationTest {
    companion object {
        @Container
        @JvmStatic
        protected val cassandra: CassandraContainer<*> =
            CassandraContainer(DockerImageName.parse("cassandra:5.0"))
                .withInitScript("cassandra-test-keyspace.cql")
                .withStartupTimeout(Duration.ofMinutes(3))

        @JvmStatic
        @DynamicPropertySource
        fun cassandraProperties(registry: DynamicPropertyRegistry) {
            registry.add("spring.cassandra.contact-points") { cassandra.host }
            registry.add("spring.cassandra.port") { cassandra.getMappedPort(9042) }
            registry.add("spring.cassandra.local-datacenter") { "datacenter1" }
            registry.add("spring.cassandra.keyspace-name") { "nfolio_test" }
            registry.add("spring.cassandra.schema-action") { "CREATE_IF_NOT_EXISTS" }
        }
    }
}
