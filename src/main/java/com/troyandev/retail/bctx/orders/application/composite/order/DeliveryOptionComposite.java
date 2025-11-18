package com.troyandev.retail.bctx.orders.application.composite.order;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryOptionId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryPrice;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record DeliveryOptionComposite(
    StoreOrderDeliveryOptionId id,
    StoreOrderDeliveryName name,
    StoreOrderDeliveryDescription description,
    StoreOrderDeliveryPrice price)
    implements CompositeDomainObject {}
