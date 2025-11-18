package com.troyandev.retail.core.domain.model.security.role;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record RoleDescription(@Column(name = "description") @JsonValue String value)
    implements DomainAttribute {

}
