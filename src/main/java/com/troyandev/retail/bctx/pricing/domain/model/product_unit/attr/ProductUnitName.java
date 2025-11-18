package com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductUnitName(@JsonValue @Column(name = "name") String value)
    implements DomainAttribute {
}
