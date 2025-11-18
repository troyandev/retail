package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.orders.domain.model.order.Order;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDelivery;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryAddressId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryOptionId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryPrice;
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
import com.troyandev.retail.test.infra.AbstractInfraTest;

class OrderItemRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private OrderItemRepository orderItemRepository;

  @Test
  @Sql("update-order-item.sql")
  void shouldReturnOrderItem_whenFindById_givenExistingId() {
    // given
    LocalDateTime expectedDate = LocalDateTime.of(LocalDate.of(2024, 8, 17), LocalTime.MIN);
    Order expectedOrder =
        Order.builder()
            .id(new OrderId(1))
            .customerId(new OrderCustomerId(1))
            .orderDate(new OrderDateTime(expectedDate))
            .status(new OrderStatus("Pending"))
            .description(new OrderDescription("Order description"))
            .price(OrderPrice.of("100.00"))
            .build();

    StoreOrderDelivery expectedDelivery =
        StoreOrderDelivery.builder()
            .optionId(new StoreOrderDeliveryOptionId(1))
            .addressId(new StoreOrderDeliveryAddressId(2))
            .name(new StoreOrderDeliveryName("delivery"))
            .description(new StoreOrderDeliveryDescription("Delivery description"))
            .price(StoreOrderDeliveryPrice.of("10.01"))
            .build();

    StoreOrder expectedStoreOrder =
        StoreOrder.builder()
            .id(new StoreOrderId(1))
            .status(StoreOrderStatus.PENDING)
            .order(expectedOrder)
            .description(new StoreOrderDescription("Store order description"))
            .vendorId(new StoreOrderVendorId(1))
            .storeId(new StoreOrderStoreId(1))
            .delivery(expectedDelivery)
            .price(StoreOrderPrice.of("110.01"))
            .build();

    OrderItemId givenOrderItemId = new OrderItemId(1);

    OrderItem expectedOrderItem =
        OrderItem.builder()
            .id(givenOrderItemId)
            .storeOrder(expectedStoreOrder)
            .productOfferId(new OrderItemProductOfferId(1))
            .productOfferDescription(
                new OrderItemProductOfferDescription("Product offer description"))
            .quantity(OrderItemQuantity.of("10.0"))
            .price(OrderItemPrice.of("100.00"))
            .offerPrice(OrderItemProductOfferPrice.of("10.00"))
            .productId(new OrderItemProductId(1))
            .productName(new OrderItemProductName("apple"))
            .productDescription(new OrderItemProductDescription("red apples"))
            .productUnitName(new OrderItemProductUnitName("kg"))
            .productUnitDescription(new OrderItemProductUnitDescription("Kilograms"))
            .build();

    // when
    OrderItem actual = orderItemRepository.findById(givenOrderItemId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields(
            "version",
            "auditMetaData",
            "storeOrder.auditMetaData",
            "storeOrder.version",
            "storeOrder.orderItems",
            "storeOrder.order")
        .isEqualTo(expectedOrderItem);
  }
}
