package com.troyandev.retail.bctx.orders.application.composite.order.vendor;

import lombok.Builder;

import java.util.List;

import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.OrderItemComposite;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

@Builder
public record OrderVendorDetailsComposite(
    StoreOrderId storeOrderId,
    EntityVersion storeOrderVersion,
    OrderDateTime orderDate,
    StoreOrderStatus orderStatus,
    List<StoreOrderStatus> availableStatuses,
    StoreOrderDescription orderDescription,
    CustomerWithAddressComposite customer,
    DeliveryComposite delivery,
    List<OrderItemComposite> orderItems,
    StoreOrderStoreId storeId,
    StoreOrderPrice orderPrice)
    implements CompositeApplicationObject {}
