package com.troyandev.retail.bctx.orders.domain.model.order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderStatus(@JsonValue @Column(name = "status") String value)
    implements DomainAttribute {

}
