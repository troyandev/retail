package com.troyandev.retail.core.domain.model.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeDescription;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeId;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeName;

public record PrivilegeProjection(
    PrivilegeId id, PrivilegeName name, PrivilegeDescription description) {

  @QueryProjection
  public PrivilegeProjection(
      PrivilegeId id, PrivilegeName name, PrivilegeDescription description, Integer version) {
    this(id, name, description);
  }
}
