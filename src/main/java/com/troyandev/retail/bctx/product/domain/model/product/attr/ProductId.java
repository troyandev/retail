package com.troyandev.retail.bctx.product.domain.model.product.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record ProductId(
    @SequenceGenerator(
            name = "product_id_seq",
            sequenceName = "product_id_seq",
            schema = "product",
            allocationSize = 1)
        @GeneratedValue(generator = "product_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {}
