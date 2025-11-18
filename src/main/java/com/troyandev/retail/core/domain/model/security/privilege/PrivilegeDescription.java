package com.troyandev.retail.core.domain.model.security.privilege;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record PrivilegeDescription(@Column(name = "description") @JsonValue String value)
    implements DomainAttribute {

}
