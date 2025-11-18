package com.troyandev.retail.core.domain.model.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.role.RoleDescription;
import com.troyandev.retail.core.domain.model.security.role.RoleId;
import com.troyandev.retail.core.domain.model.security.role.RoleName;

public record RoleProjection(
    RoleId id,
    RoleName name,
    RoleDescription description,
    EntityVersion version,
    Integer privilegeCount) {

  @QueryProjection
  public RoleProjection(
      RoleId id,
      RoleName name,
      RoleDescription description,
      Integer version,
      Integer privilegeCount) {
    this(id, name, description, new EntityVersion(version), privilegeCount);
  }
}
