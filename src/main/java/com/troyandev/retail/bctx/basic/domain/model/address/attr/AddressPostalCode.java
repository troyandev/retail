package com.troyandev.retail.bctx.basic.domain.model.address.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record AddressPostalCode(
    @Column(name = "postal_code") @Pattern(regexp = "^\\d{2}-\\d{3}$") @JsonValue String value)
    implements DomainAttribute {
}
