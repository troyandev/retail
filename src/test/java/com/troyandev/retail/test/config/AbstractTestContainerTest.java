package com.troyandev.retail.test.config;

import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Container;

@ActiveProfiles("test")
@ImportTestcontainers
public abstract class AbstractTestContainerTest {

  @SuppressWarnings({"rawtypes", "resource"})
  @Container
  @ServiceConnection
  static final PostgreSQLContainer POSTGRE_SQL_CONTAINER =
      (PostgreSQLContainer)
          new PostgreSQLContainer("postgres:16.3")
              .withDatabaseName("publicService")
              .withUsername("retail")
              .withPassword("retail")
              .waitingFor(Wait.defaultWaitStrategy());

  static {
    POSTGRE_SQL_CONTAINER.start();
  }
}
