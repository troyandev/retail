package com.troyandev.retail.core.application.role;

import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeId;
import com.troyandev.retail.core.domain.model.security.role.RoleId;

public record RoleRemovePrivilegeRequest(
    RoleId roleId, PrivilegeId privilegeId, EntityVersion roleVersion) {}
