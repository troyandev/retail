package com.troyandev.retail.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditUser;

@Configuration
@EnableJpaAuditing
public class PersistenceConfig {

  @Bean
  AuditorAware<AuditUser> auditorProvider() {
    return new SpringSecurityAuditorAware();
  }
}
