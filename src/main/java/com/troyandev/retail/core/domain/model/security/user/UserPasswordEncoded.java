package com.troyandev.retail.core.domain.model.security.user;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
@JsonIgnoreType
public record UserPasswordEncoded(
    @Column(nullable = false, name = "password") @NotBlank String value)
    implements DomainAttribute {}
