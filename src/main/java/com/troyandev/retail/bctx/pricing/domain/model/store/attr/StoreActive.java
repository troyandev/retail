package com.troyandev.retail.bctx.pricing.domain.model.store.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreActive(@JsonValue @Column(name = "active") Boolean value)
    implements DomainAttribute {

}
