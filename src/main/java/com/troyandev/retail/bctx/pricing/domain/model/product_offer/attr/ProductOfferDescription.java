package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferDescription(@JsonValue @Column(name = "description") String value)
    implements DomainAttribute {

}
