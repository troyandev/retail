package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.orders.domain.composite.OrderItemForOrderCreation;
import com.troyandev.retail.bctx.orders.domain.ext.PricingExtDomainService;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemQuantity;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemStatus;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class OrderItemFactory implements DomainFactory {

  private static final OrderItemStatus NEW_ORDER_ITEM_STATUS = new OrderItemStatus("pending");

  private final PricingExtDomainService pricingExtDomainService;

  OrderItemFactory(PricingExtDomainService pricingExtDomainService) {
    this.pricingExtDomainService = pricingExtDomainService;
  }

  public OrderItem create(StoreOrder storeOrder, OrderItemForOrderCreation orderCreationItem) {

    ProductOfferForOrderProjection productOffer =
        pricingExtDomainService.getProductOfferVendorStoreIds(orderCreationItem.productOfferId());

    OrderItemQuantity quantity = orderCreationItem.quantity();

    OrderItemPrice orderItemPrice = OrderItemPrice.calculate(quantity, productOffer.price());

    return new OrderItem(
        storeOrder,
        orderCreationItem.productOfferId(),
        OrderItemProductOfferPrice.of(productOffer.price()),
        OrderItemProductName.of(productOffer.productName()),
        OrderItemProductDescription.of(productOffer.productDescription()),
        orderCreationItem.quantity(),
        NEW_ORDER_ITEM_STATUS,
        OrderItemProductId.of(productOffer.productId()),
        OrderItemProductUnitName.of(productOffer.unitName()),
        OrderItemProductUnitDescription.of(productOffer.unitDescription()),
        OrderItemProductOfferDescription.of(productOffer.description()),
        orderItemPrice);
  }
}
