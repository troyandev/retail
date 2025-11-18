package com.troyandev.retail.bctx.orders.domain.model.store_order;

import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.PENDING;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.orders.domain.composite.StoreOrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.model.order.Order;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDelivery;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryAddressId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.OrderItemFactory;
import com.troyandev.retail.bctx.orders.domain.service.PricingExternalDomainService;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class StoreOrderFactory implements DomainFactory {

  private final OrderItemFactory orderItemFactory;
  private final PricingExternalDomainService pricingExtAppSvc;

  StoreOrderFactory(
      OrderItemFactory orderItemFactory, PricingExternalDomainService pricingExtAppSvc) {
    this.orderItemFactory = orderItemFactory;
    this.pricingExtAppSvc = pricingExtAppSvc;
  }

  public StoreOrder create(
      Order order,
      StoreOrderCreationComposite storeOrderCreationComposite,
      StoreOrderDeliveryAddressId addressId) {

    return createStoreOrder(order, storeOrderCreationComposite, addressId);
  }

  public StoreOrder create(Order order, StoreOrderCreationComposite storeOrderCreationComposite) {

    return createStoreOrder(order, storeOrderCreationComposite, null);
  }

  private StoreOrder createStoreOrder(
      Order order,
      StoreOrderCreationComposite storeOrderCreationComposite,
      StoreOrderDeliveryAddressId addressId) {

    DeliveryOptionProjection deliveryOption =
        pricingExtAppSvc.getDeliveryOption(storeOrderCreationComposite.deliveryOptionId());

    StoreOrderDelivery storeOrderDelivery =
        new StoreOrderDelivery(
            storeOrderCreationComposite.deliveryOptionId(),
            addressId,
            StoreOrderDeliveryDescription.from(deliveryOption.description()),
            StoreOrderDeliveryName.from(deliveryOption.name()),
            StoreOrderDeliveryPrice.from(deliveryOption.price()));

    StoreOrderDescription description = null;

    if (order.getDescription() != null) {
      description = StoreOrderDescription.from(order.getDescription());
    }

    StoreOrder storeOrder =
        new StoreOrder(
            PENDING,
            description,
            storeOrderCreationComposite.vendorId(),
            storeOrderCreationComposite.storeId(),
            order,
            storeOrderDelivery);

    storeOrderCreationComposite.orderItemForOrderCreations().stream()
        .map(c -> orderItemFactory.create(storeOrder, c))
        .forEach(storeOrder::addOrderItemAndUpdateTotalPrice);

    return storeOrder;
  }
}
