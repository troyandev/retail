package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record StoreOrderId(
    @SequenceGenerator(
            name = "store_order_id_seq",
            sequenceName = "store_order_id_seq",
            schema = "orders",
            allocationSize = 1)
        @GeneratedValue(generator = "store_order_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
