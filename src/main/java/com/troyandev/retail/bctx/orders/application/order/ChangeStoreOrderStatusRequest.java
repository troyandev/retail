package com.troyandev.retail.bctx.orders.application.order;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

public record ChangeStoreOrderStatusRequest(
    StoreOrderId storeOrderId, StoreOrderStatus status, EntityVersion version)
    implements CompositeApplicationObject {}
