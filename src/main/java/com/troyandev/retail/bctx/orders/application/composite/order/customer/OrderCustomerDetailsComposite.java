package com.troyandev.retail.bctx.orders.application.composite.order.customer;

import lombok.Builder;

import java.util.List;

import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record OrderCustomerDetailsComposite(
    OrderId id,
    OrderDateTime orderDate,
    OrderStatus orderStatus,
    OrderDescription orderDescription,
    List<StoreOrderForCustomerComposite> storeOrders,
    OrderPrice totalPrice)
    implements CompositeDomainObject {}
