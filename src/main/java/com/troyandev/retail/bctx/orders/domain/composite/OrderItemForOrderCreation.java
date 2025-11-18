package com.troyandev.retail.bctx.orders.domain.composite;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemQuantity;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record OrderItemForOrderCreation(
    @Valid @NotNull OrderItemProductOfferId productOfferId,
    @Valid @NotNull OrderItemQuantity quantity)
    implements CompositeDomainObject {}
