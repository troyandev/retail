package com.troyandev.retail.bctx.orders.domain.model.order;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.orders.domain.composite.OrderDateAndCustomerIdProjection;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class OrderRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private OrderRepository orderRepository;

  @Test
  @Sql("update-order.sql")
  void shouldReturnOrder_whenFindById_givenExistingId() {
    // given
    LocalDateTime expectedDate = LocalDateTime.of(LocalDate.of(2024, 8, 17), LocalTime.MIN);

    OrderId givenOrderId = new OrderId(1);

    Order expectedOrder =
        Order.builder()
            .id(givenOrderId)
            .customerId(new OrderCustomerId(1))
            .orderDate(new OrderDateTime(expectedDate))
            .status(new OrderStatus("Pending"))
            .description(new OrderDescription("Order description"))
            .storeOrders(new ArrayList<>())
            .price(OrderPrice.of("10.00"))
            .build();

    // when
    Order actual = orderRepository.findById(givenOrderId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData", "storeOrders")
        .isEqualTo(expectedOrder);
  }

  @Test
  @Sql("read-orders-by-customer.sql")
  void shouldReadOrder_whenListOrdersByCustomerId_givenCustomerId() {
    // given
    OrderCustomerId givenCustomerId = new OrderCustomerId(1);

    List<OrderId> expectedOrders = List.of(new OrderId(1));

    // when
    List<OrderId> actual = orderRepository.listOrdersByCustomerId(givenCustomerId);

    // then
    assertThat(actual).isEqualTo(expectedOrders);
  }

  @Test
  @Sql("read-orders-by-product-offer-ids.sql")
  void shouldReturnOrderComposites_whenListOrdersByProductOfferIds_givenProductOfferIds() {
    // given
    StoreOrderVendorId givenOrderItemVendorId = new StoreOrderVendorId(1);

    List<StoreOrderId> expectedOrders = List.of(new StoreOrderId(1));

    // when
    List<StoreOrderId> actual = orderRepository.listOrdersByProductOfferIds(givenOrderItemVendorId);

    // then
    assertThat(actual).isEqualTo(expectedOrders);
  }

  @Test
  @Sql("read-orders-by-product-offer-ids.sql")
  void
      shouldReturnOrderDateAndCustomerIdComposite_whenGetOrderDateAndCustomerId_givenStoreOrderId() {
    // given

    OrderDateAndCustomerIdProjection expected =
        new OrderDateAndCustomerIdProjection(
            new OrderDateTime(LocalDateTime.of(2024, 8, 17, 0, 0)), new OrderCustomerId(1));

    // when
    StoreOrderId givenStoreOrderId = new StoreOrderId(1);
    OrderDateAndCustomerIdProjection actual =
        orderRepository.getOrderDateAndCustomerId(givenStoreOrderId);

    // then
    assertThat(actual).isEqualTo(expected);
  }
}
