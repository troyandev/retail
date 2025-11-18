package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record OrderItemId(
    @SequenceGenerator(
            name = "order_item_id_seq",
            sequenceName = "order_item_id_seq",
            schema = "orders",
            allocationSize = 1)
        @GeneratedValue(generator = "order_item_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
