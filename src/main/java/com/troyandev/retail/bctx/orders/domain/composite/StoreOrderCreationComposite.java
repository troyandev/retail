package com.troyandev.retail.bctx.orders.domain.composite;

import java.util.Set;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryOptionId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record StoreOrderCreationComposite(
    StoreOrderStoreId storeId,
    StoreOrderVendorId vendorId,
    StoreOrderDeliveryOptionId deliveryOptionId,
    Set<OrderItemForOrderCreation> orderItemForOrderCreations)
    implements CompositeDomainObject {}
