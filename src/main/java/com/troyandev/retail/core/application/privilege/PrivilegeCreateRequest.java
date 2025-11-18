package com.troyandev.retail.core.application.privilege;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeDescription;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeName;

public record PrivilegeCreateRequest(
    @Valid @NotNull PrivilegeName name, @Valid @NotNull PrivilegeDescription description) {}
