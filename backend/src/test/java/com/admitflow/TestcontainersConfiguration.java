package com.admitflow;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Spins up a real PostgreSQL (same major version as docker-compose.yml) for
 * tests, so tenant-isolation and numbering tests exercise the real database
 * and real Flyway migrations instead of an embedded fake.
 * Requires a running Docker daemon (locally and on GitHub Actions runners).
 */
@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"))
                .withDatabaseName("admitflow_test")
                .withUsername("admitflow")
                .withPassword("admitflow");
    }
}
