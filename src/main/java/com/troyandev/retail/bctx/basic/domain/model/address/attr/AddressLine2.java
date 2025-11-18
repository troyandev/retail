package com.troyandev.retail.bctx.basic.domain.model.address.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record AddressLine2(@Column(name = "address_line_2") @JsonValue String value)
    implements DomainAttribute {

}
