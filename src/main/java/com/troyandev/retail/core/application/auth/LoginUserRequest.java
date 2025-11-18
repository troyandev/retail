package com.troyandev.retail.core.application.auth;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

public record LoginUserRequest(
    @Valid @NotNull UserEmail email, @Valid @NotNull UserPassword password)
    implements CompositeApplicationObject {}
