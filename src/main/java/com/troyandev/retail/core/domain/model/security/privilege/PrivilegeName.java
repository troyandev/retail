package com.troyandev.retail.core.domain.model.security.privilege;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record PrivilegeName(
    @Column(name = "name") @JsonValue @Pattern(regexp = "^(?!ROLE_).*") String value)
    implements DomainAttribute {

}
