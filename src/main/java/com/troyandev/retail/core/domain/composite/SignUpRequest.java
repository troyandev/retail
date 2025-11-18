package com.troyandev.retail.core.domain.composite;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.application.auth.UserPassword;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

@Builder
public record SignUpRequest(
    @Valid @NotNull UserEmail email,
    @Valid @NotNull UserPassword password,
    @Valid @NotNull UserFullName fullName)
    implements CompositeDomainObject {}
