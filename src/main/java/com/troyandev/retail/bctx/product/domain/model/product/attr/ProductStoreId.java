package com.troyandev.retail.bctx.product.domain.model.product.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductStoreId(@JsonValue @Column(name = "pricing_store_id") Integer value)
    implements DomainAttribute {

}
