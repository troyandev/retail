package com.troyandev.retail.core.domain.model.security.privilege;

import org.springframework.stereotype.Component;

import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class PrivilegeFactory implements DomainFactory {

  public Privilege create(PrivilegeName name, PrivilegeDescription description) {
    return new Privilege(name, description);
  }
}
