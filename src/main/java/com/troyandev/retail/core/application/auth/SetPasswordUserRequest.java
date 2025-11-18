package com.troyandev.retail.core.application.auth;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserId;

public record SetPasswordUserRequest(
    @Valid @NotNull UserId userId,
    @Valid @NotNull UserPassword newPassword,
    @Valid @NotNull EntityVersion userVersion)
    implements CompositeApplicationObject {}
