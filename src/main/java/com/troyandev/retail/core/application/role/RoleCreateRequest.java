package com.troyandev.retail.core.application.role;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.domain.model.security.role.RoleDescription;
import com.troyandev.retail.core.domain.model.security.role.RoleName;

public record RoleCreateRequest(
    @Valid @NotNull RoleName name, @Valid @NotNull RoleDescription description) {}
