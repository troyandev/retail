package com.troyandev.retail.core.domain.model.security.user;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record UserEmail(
    @Column(unique = true, length = 100, nullable = false, name = "email") @Email @JsonValue
        String value)
    implements DomainAttribute {

}
