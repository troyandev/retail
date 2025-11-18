package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record ProductOfferId(
    @SequenceGenerator(
            name = "product_offer_id_seq",
            sequenceName = "product_offer_id_seq",
            schema = "pricing",
            allocationSize = 1)
        @GeneratedValue(generator = "product_offer_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
