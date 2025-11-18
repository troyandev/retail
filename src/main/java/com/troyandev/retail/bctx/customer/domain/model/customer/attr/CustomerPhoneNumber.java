package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record CustomerPhoneNumber(@Column(name = "phone_number") @JsonValue Integer value)
    implements DomainAttribute {

}
