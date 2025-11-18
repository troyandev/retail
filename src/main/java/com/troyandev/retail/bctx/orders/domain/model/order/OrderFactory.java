package com.troyandev.retail.bctx.orders.domain.model.order;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.orders.domain.composite.OrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.ext.BasicExtAppSvc;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrderFactory;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryAddressId;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class OrderFactory implements DomainFactory {

  private final StoreOrderFactory storeOrderFactory;
  private final BasicExtAppSvc basicExtAppSvc;

  OrderFactory(StoreOrderFactory storeOrderFactory, BasicExtAppSvc basicExtAppSvc) {
    this.storeOrderFactory = storeOrderFactory;
    this.basicExtAppSvc = basicExtAppSvc;
  }

  public Order createOrder(
      OrderCreationComposite orderCreationComposite, OrderCustomerId customerId) {

    Order order =
        new Order(
            customerId,
            new OrderDateTime(LocalDateTime.now()),
            new OrderStatus("pending"),
            orderCreationComposite.description());

    final Optional<StoreOrderDeliveryAddressId> addressId = getAddressId(orderCreationComposite);

    if (addressId.isPresent()) {
      orderCreationComposite.items().stream()
          .map(c -> storeOrderFactory.create(order, c, addressId.get()))
          .forEach(order::addStoreOrderAndCalculatePrice);
    } else {
      orderCreationComposite.items().stream()
          .map(c -> storeOrderFactory.create(order, c))
          .forEach(order::addStoreOrderAndCalculatePrice);
    }

    return order;
  }

  private Optional<StoreOrderDeliveryAddressId> getAddressId(
      OrderCreationComposite orderCreationComposite) {
    if (orderCreationComposite.addressCreationComposite() == null) {
      return Optional.empty();
    }
    return Optional.of(
        StoreOrderDeliveryAddressId.from(
            basicExtAppSvc.addAddress(orderCreationComposite.addressCreationComposite())));
  }
}
