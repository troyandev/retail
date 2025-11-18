package com.troyandev.retail.bctx.pricing.domain.model.store.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record StoreId(
    @SequenceGenerator(
            name = "store_id_seq",
            sequenceName = "store_id_seq",
            schema = "pricing",
            allocationSize = 1)
        @GeneratedValue(generator = "store_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
