package com.troyandev.retail.core.domain.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;
import com.troyandev.retail.core.domain.model.security.user.UserId;

public record UserInfoProjection(
    UserId id,
    UserEmail email,
    UserFullName fullName,
    EntityVersion version,
    Integer numberOfRoles) {

  @QueryProjection
  public UserInfoProjection(
      UserId id, UserEmail email, UserFullName fullName, Integer version, Integer numberOfRoles) {
    this(id, email, fullName, new EntityVersion(version), numberOfRoles);
  }
}
