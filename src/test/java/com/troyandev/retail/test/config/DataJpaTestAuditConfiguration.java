package com.troyandev.retail.test.config;

import java.util.Optional;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditUser;

@TestConfiguration
@EnableJpaAuditing
public class DataJpaTestAuditConfiguration {

  @Bean
  AuditorAware<AuditUser> auditorProvider() {
    return new AuditorAware<>() {

      @Override
      public Optional<AuditUser> getCurrentAuditor() {
        return Optional.of(new AuditUser("test user"));
      }
    };
  }
}
