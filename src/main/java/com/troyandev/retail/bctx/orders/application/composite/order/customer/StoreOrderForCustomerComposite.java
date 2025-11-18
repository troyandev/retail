package com.troyandev.retail.bctx.orders.application.composite.order.customer;

import java.util.List;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.OrderItemComposite;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;

public record StoreOrderForCustomerComposite(
    StoreOrderStoreId storeId,
    StoreOrderStatus storeOrderStatus,
    StoreName storeName,
    AddressProjection storeAddress,
    VendorEmail vendorEmail,
    VendorPhoneNumber vendorPhoneNumber,
    DeliveryComposite delivery,
    List<OrderItemComposite> orderItems,
    StoreOrderPrice totalPrice)
    implements CompositeApplicationObject {}
