package com.troyandev.retail.test.config;

import static com.troyandev.retail.test.config.AbstractTestContainerTest.POSTGRE_SQL_CONTAINER;

import java.util.List;

import org.springframework.boot.devtools.restart.RestartScope;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.BindMode;
import org.testcontainers.containers.PostgreSQLContainer;

@ActiveProfiles("test")
@TestConfiguration(proxyBeanMethods = false)
public class ContainersConfig {

  int hostPort = 6380;
  int containerExposedPort = 5432;

  @SuppressWarnings("unchecked")
  @Bean
  @ServiceConnection
  @RestartScope
  PostgreSQLContainer<?> postgreSqlContainer() {
    POSTGRE_SQL_CONTAINER.setPortBindings(List.of("5432:5432"));
    return (PostgreSQLContainer<?>)
        POSTGRE_SQL_CONTAINER.withFileSystemBind(
            "local-env/postgres_data", "/var/lib/postgresql/data", BindMode.READ_WRITE);
  }
}
