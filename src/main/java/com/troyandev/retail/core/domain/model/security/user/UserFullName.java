package com.troyandev.retail.core.domain.model.security.user;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record UserFullName(
    @Column(nullable = false, name = "full_name") @NotBlank @JsonValue String value)
    implements DomainAttribute {}
