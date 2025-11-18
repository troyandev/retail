package com.troyandev.retail.core.application.auth;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;

public record ChangePasswordUserRequest(
    @Valid @NotNull UserPassword currenntPassword, @Valid @NotNull UserPassword newPassword)
    implements CompositeApplicationObject {}
