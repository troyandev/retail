package com.troyandev.retail.bctx.orders.domain.model.order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record OrderId(
    @SequenceGenerator(
            name = "order_id_seq",
            sequenceName = "order_id_seq",
            schema = "orders",
            allocationSize = 1)
        @GeneratedValue(generator = "order_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
