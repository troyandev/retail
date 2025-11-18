package com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record DeliveryOptionName(@JsonValue @Column(name = "name") String value)
    implements DomainAttribute {

}
