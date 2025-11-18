package com.troyandev.retail.core.application.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

public record UserUpdateRequest(
    @Valid @NotNull UserFullName fullName, @Valid @NotNull EntityVersion version) {}
