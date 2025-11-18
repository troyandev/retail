package com.troyandev.retail.core.domain.model.security.role;

import java.util.HashSet;

import org.springframework.stereotype.Component;

import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class RoleFactory implements DomainFactory {

  public Role create(RoleName name, RoleDescription description) {
    return new Role(name, description, new HashSet<>());
  }
}
