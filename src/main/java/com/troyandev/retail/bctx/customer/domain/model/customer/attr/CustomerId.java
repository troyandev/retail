package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record CustomerId(
    @SequenceGenerator(
            name = "customer_id_seq",
            sequenceName = "customer_id_seq",
            schema = "customer",
            allocationSize = 1)
        @GeneratedValue(generator = "customer_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
