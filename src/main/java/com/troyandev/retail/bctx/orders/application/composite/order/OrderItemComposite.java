package com.troyandev.retail.bctx.orders.application.composite.order;

import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemQuantity;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record OrderItemComposite(
    OrderItemId id,
    OrderItemQuantity quantity,
    OrderItemProductId productId,
    OrderItemProductName productName,
    OrderItemProductDescription productDescription,
    OrderItemProductOfferId productOfferId,
    OrderItemProductOfferDescription productOfferDescripton,
    OrderItemProductOfferPrice productOfferPrice,
    OrderItemProductUnitName productUnitName,
    OrderItemProductUnitDescription productUnitDescription,
    OrderItemPrice price)
    implements CompositeDomainObject {}
