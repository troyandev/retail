package com.troyandev.retail.config;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditUser;

class SpringSecurityAuditorAware implements AuditorAware<AuditUser> {

  @Override
  public Optional<AuditUser> getCurrentAuditor() {

    return Optional.ofNullable(SecurityContextHolder.getContext())
        .map(SecurityContext::getAuthentication)
        .filter(Authentication::isAuthenticated)
        .map(Authentication::getPrincipal)
        .map(Object::toString)
        .map(AuditUser::new);
  }
}
