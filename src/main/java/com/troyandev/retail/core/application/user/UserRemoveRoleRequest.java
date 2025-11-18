package com.troyandev.retail.core.application.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.role.RoleId;
import com.troyandev.retail.core.domain.model.security.user.UserId;

public record UserRemoveRoleRequest(
    @Valid @NotNull UserId userId,
    @Valid @NotNull RoleId roleId,
    @Valid @NotNull EntityVersion userVersion) {}
