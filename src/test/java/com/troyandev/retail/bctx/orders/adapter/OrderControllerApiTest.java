package com.troyandev.retail.bctx.orders.adapter;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLatitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLongitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.bctx.orders.adapter.order.OrderController;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryOptionComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.OrderItemComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.customer.OrderCustomerDetailsComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.customer.StoreOrderForCustomerComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.vendor.OrderVendorDetailsComposite;
import com.troyandev.retail.bctx.orders.application.order.ChangeStoreOrderStatusRequest;
import com.troyandev.retail.bctx.orders.domain.composite.OrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.composite.OrderItemForOrderCreation;
import com.troyandev.retail.bctx.orders.domain.composite.StoreOrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrderRepository;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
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
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.TestUser;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class OrderControllerApiTest extends AbstractApiTest {

  @Autowired private StoreOrderRepository storeOrderRepository;

  /**
   * This test verifies the functionality of listing all orders for a customer by their email.
   * {@link OrderController#listAllOrdersByCustomer(java.security.Principal)}
   */
  @Test
  @Sql("read-orders-by-customer-email.sql")
  void shouldReturnOrdersForCustomerTest_whenListOrdersByCustomer_givenCustomerEmail() {
    // given
    LocalDateTime expectedDate = LocalDateTime.of(LocalDate.of(2024, 8, 17), LocalTime.MIN);

    OrderItemComposite expectedOrderItem =
        new OrderItemComposite(
            new OrderItemId(1),
            OrderItemQuantity.of("10.0"),
            new OrderItemProductId(1),
            new OrderItemProductName("apple"),
            new OrderItemProductDescription("red apples"),
            new OrderItemProductOfferId(1),
            new OrderItemProductOfferDescription("Product offer description"),
            OrderItemProductOfferPrice.of("10.00"),
            new OrderItemProductUnitName("kg"),
            new OrderItemProductUnitDescription("Kilograms"),
            OrderItemPrice.of("100.00"));

    OrderItemComposite expectedOrderItem2 =
        new OrderItemComposite(
            new OrderItemId(2),
            OrderItemQuantity.of("10.0"),
            new OrderItemProductId(1),
            new OrderItemProductName("apple"),
            new OrderItemProductDescription("red apples"),
            new OrderItemProductOfferId(1),
            new OrderItemProductOfferDescription("Product offer description"),
            OrderItemProductOfferPrice.of("10.00"),
            new OrderItemProductUnitName("kg"),
            new OrderItemProductUnitDescription("Kilograms"),
            OrderItemPrice.of("100.00"));

    DeliveryComposite expectedDeliveryComposite = getExpectedDeliveryOption();
    AddressProjection expectedAddress = getDefaultCustomerAddress();

    StoreOrderForCustomerComposite expectedStoreOrderForCustomerComposite =
        new StoreOrderForCustomerComposite(
            new StoreOrderStoreId(1),
            StoreOrderStatus.PENDING,
            new StoreName("store"),
            expectedAddress,
            new VendorEmail("test@mail.com"),
            new VendorPhoneNumber(1111111),
            expectedDeliveryComposite,
            List.of(expectedOrderItem),
            StoreOrderPrice.of("110.01"));

    DeliveryComposite expectedDeliveryWithoutAddressComposite = getExpectedDeliveryOption2();

    StoreOrderForCustomerComposite expectedStoreOrderForCustomerComposite2 =
        new StoreOrderForCustomerComposite(
            new StoreOrderStoreId(1),
            StoreOrderStatus.PENDING,
            new StoreName("store"),
            expectedAddress,
            new VendorEmail("test@mail.com"),
            new VendorPhoneNumber(1111111),
            expectedDeliveryWithoutAddressComposite,
            List.of(expectedOrderItem2),
            StoreOrderPrice.of("100.00"));

    OrderCustomerDetailsComposite expectedCustomerDetailsComposite =
        new OrderCustomerDetailsComposite(
            new OrderId(1),
            new OrderDateTime(expectedDate),
            new OrderStatus("Pending"),
            new OrderDescription("Order description"),
            List.of(
                expectedStoreOrderForCustomerComposite, expectedStoreOrderForCustomerComposite2),
            OrderPrice.of("210.01"));

    List<OrderCustomerDetailsComposite> expectedOrders = List.of(expectedCustomerDetailsComposite);

    // when
    Response actual = api(new TestUser("customer@mail.com")).get("/orders/for-customer");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(OrderCustomerDetailsComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedOrders);
  }

  private AddressProjection getDefaultCustomerAddress() {
    return new AddressProjection(
        new AddressId(1),
        new AddressCountry("Poland"),
        new AddressCity("Warszawa"),
        new AddressPostalCode("00-712"),
        new AddressLine1("Bluszczańska 61"),
        new AddressLine2("lokal U3"),
        new AddressLocation(
            new AddressLatitude(new BigDecimal("52.20890")),
            new AddressLongitude(new BigDecimal("21.06631"))));
  }

  private DeliveryComposite getExpectedDeliveryOption() {

    DeliveryOptionComposite expectedDeliveryOption =
        new DeliveryOptionComposite(
            new StoreOrderDeliveryOptionId(1),
            new StoreOrderDeliveryName("delivery"),
            new StoreOrderDeliveryDescription("Delivery description"),
            StoreOrderDeliveryPrice.of("10.01"));

    AddressProjection expectedDeliveryAddress = getDefaultDeliveryAddress();

    return new DeliveryComposite(expectedDeliveryOption, expectedDeliveryAddress);
  }

  private DeliveryComposite getExpectedDeliveryOption2() {

    DeliveryOptionComposite expectedDeliveryOption =
        new DeliveryOptionComposite(
            new StoreOrderDeliveryOptionId(2),
            new StoreOrderDeliveryName("delivery"),
            new StoreOrderDeliveryDescription("Delivery description"),
            StoreOrderDeliveryPrice.of("0.00"));

    return new DeliveryComposite(expectedDeliveryOption);
  }

  private AddressProjection getDefaultDeliveryAddress() {
    return new AddressProjection(
        new AddressId(2),
        new AddressCountry("Poland"),
        new AddressCity("Warszawa"),
        new AddressPostalCode("00-712"),
        new AddressLine1("Delivery street"),
        new AddressLine2("delivery house"),
        new AddressLocation(
            new AddressLatitude(new BigDecimal("52.12345")),
            new AddressLongitude(new BigDecimal("21.01234"))));
  }

  @Test
  @Sql("read-orders-by-vendor-email.sql")
  void shouldReturnOrdersForVendorTest_whenListOrdersByVendor_givenVendorEmail() {
    // given
    LocalDateTime expectedDate = LocalDateTime.of(LocalDate.of(2024, 8, 17), LocalTime.MIN);

    CustomerWithAddressComposite expectedCustomerWithAddressComposite =
        getCustomerWithAddressComposite();

    DeliveryComposite expectedDeliveryComposite = getExpectedDeliveryOption();
    DeliveryComposite expectedDeliveryComposite2 = getExpectedDeliveryOption2();

    OrderItemComposite expectedOrderItemVendorComposite = getOrderItemVendorComposite();
    OrderItemComposite expectedOrderItemVendorComposite2 = getOrderItemVendorComposite2();

    OrderVendorDetailsComposite expectedOrderVendorDetailsComposite =
        new OrderVendorDetailsComposite(
            new StoreOrderId(1),
            new EntityVersion(1),
            new OrderDateTime(expectedDate),
            StoreOrderStatus.PENDING,
            List.of(CONFIRMED, CANCELLED),
            new StoreOrderDescription("Store order description"),
            expectedCustomerWithAddressComposite,
            expectedDeliveryComposite,
            List.of(expectedOrderItemVendorComposite),
            new StoreOrderStoreId(1),
            StoreOrderPrice.of("110.01"));

    OrderVendorDetailsComposite expectedOrderVendorDetailsComposite2 =
        new OrderVendorDetailsComposite(
            new StoreOrderId(2),
            new EntityVersion(1),
            new OrderDateTime(expectedDate),
            StoreOrderStatus.PENDING,
            List.of(CONFIRMED, CANCELLED),
            null,
            expectedCustomerWithAddressComposite,
            expectedDeliveryComposite2,
            List.of(expectedOrderItemVendorComposite2),
            new StoreOrderStoreId(1),
            StoreOrderPrice.of("100.00"));

    List<OrderVendorDetailsComposite> expectedOrderVendorDetailsComposites =
        List.of(expectedOrderVendorDetailsComposite, expectedOrderVendorDetailsComposite2);

    // when
    Response actual = api().get("/orders/for-vendor");

    // then
    assertThat(actual)
        .ok()
        .asListOf(OrderVendorDetailsComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedOrderVendorDetailsComposites);
  }

  private OrderItemComposite getOrderItemVendorComposite() {
    return new OrderItemComposite(
        new OrderItemId(1),
        OrderItemQuantity.of("10.0"),
        new OrderItemProductId(1),
        new OrderItemProductName("apple"),
        new OrderItemProductDescription("red apples"),
        new OrderItemProductOfferId(1),
        new OrderItemProductOfferDescription("Product offer description"),
        OrderItemProductOfferPrice.of("10.00"),
        new OrderItemProductUnitName("kg"),
        new OrderItemProductUnitDescription("Kilograms"),
        OrderItemPrice.of("100.00"));
  }

  private OrderItemComposite getOrderItemVendorComposite2() {
    return new OrderItemComposite(
        new OrderItemId(2),
        OrderItemQuantity.of("10.0"),
        new OrderItemProductId(1),
        new OrderItemProductName("apple"),
        new OrderItemProductDescription("red apples"),
        new OrderItemProductOfferId(1),
        new OrderItemProductOfferDescription("Product offer description"),
        OrderItemProductOfferPrice.of("10.00"),
        new OrderItemProductUnitName("kg"),
        new OrderItemProductUnitDescription("Kilograms"),
        OrderItemPrice.of("100.00"));
  }

  /**
   * This test verifies the functionality of creating an order with a given.
   *
   * <p>{@link OrderController#createOrder(OrderCreationComposite)}
   */
  @Test
  @Sql("create-order.sql")
  void shouldCreateOrder_whenCreateOrder_givenOrderCreationComposite() {
    // given

    Set<OrderItemForOrderCreation> givenOrderItems =
        Set.of(
            new OrderItemForOrderCreation(
                new OrderItemProductOfferId(1), OrderItemQuantity.of("1.0")),
            new OrderItemForOrderCreation(
                new OrderItemProductOfferId(2), OrderItemQuantity.of("2.0")));

    List<StoreOrderCreationComposite> givenStoreOrderCreationComposites =
        List.of(
            new StoreOrderCreationComposite(
                new StoreOrderStoreId(1),
                new StoreOrderVendorId(1),
                new StoreOrderDeliveryOptionId(1),
                givenOrderItems));

    AddressCreationComposite givenAddressCreationComposite =
        new AddressCreationComposite(
            new AddressCountry("Poland"),
            new AddressCity("Warsaw"),
            new AddressPostalCode("12-345"),
            new AddressLine1("Bluszczańska 61"),
            new AddressLine2("lokal U3"),
            new AddressLocation(
                new AddressLatitude(new BigDecimal("52.20890")),
                new AddressLongitude(new BigDecimal("21.06631"))));

    OrderCreationComposite givenOrderCreationComposite =
        new OrderCreationComposite(
            new OrderDescription("Test order"),
            givenStoreOrderCreationComposites,
            givenAddressCreationComposite);

    // when
    Response actual = api().body(givenOrderCreationComposite).post("/orders");

    // then
    ResponseAssert.assertThat(actual).ok().as(OrderId.class).isNotNull();
  }

  /**
   * This test verifies the functionality of creating an order without providing an address. {@link
   * OrderController#createOrder(OrderCreationComposite)}
   */
  @Test
  @Sql("create-order.sql")
  void shouldCreateOrder_whenCreateOrder_givenOrderCreationCompositeWithoutAddress() {
    // given

    Set<OrderItemForOrderCreation> givenOrderItems =
        Set.of(
            new OrderItemForOrderCreation(
                new OrderItemProductOfferId(1), OrderItemQuantity.of("1.0")),
            new OrderItemForOrderCreation(
                new OrderItemProductOfferId(2), OrderItemQuantity.of("2.0")));

    List<StoreOrderCreationComposite> givenStoreOrderCreationComposites =
        List.of(
            new StoreOrderCreationComposite(
                new StoreOrderStoreId(1),
                new StoreOrderVendorId(1),
                new StoreOrderDeliveryOptionId(1),
                givenOrderItems));

    OrderCreationComposite givenOrderCreationComposite =
        new OrderCreationComposite(givenStoreOrderCreationComposites);

    // when
    Response actual = api().body(givenOrderCreationComposite).post("/orders");

    // then
    ResponseAssert.assertThat(actual).ok().as(OrderId.class).isNotNull();
  }

  /**
   * This test verifies the functionality of changing the status of a store order. {@link
   * OrderController#changeStoreOrderStatus(ChangeStoreOrderStatusRequest, java.security.Principal)}
   */
  @Test
  @Sql("order-to-change-status.sql")
  void
      shouldChangeStatusForSoreOrder_whenChangeStoreOrderStatus_givenChangeStoreOrderStatusRequest() {

    // given
    ChangeStoreOrderStatusRequest givenRequest =
        new ChangeStoreOrderStatusRequest(
            new StoreOrderId(1), StoreOrderStatus.CONFIRMED, new EntityVersion(1));

    StoreOrderStatus expectedStatus = StoreOrderStatus.CONFIRMED;
    // when

    Response actual = api().body(givenRequest).post("/orders/store-order/change-status");
    // then

    assertThat(actual).ok();

    StoreOrder storeOrder = storeOrderRepository.findById(new StoreOrderId(1));
    assertThat(storeOrder).extracting(StoreOrder::getStatus).isEqualTo(expectedStatus);
  }

  /**
   * This test verifies the functionality of retrieving order details for a vendor by store order
   * ID. {@link OrderController#orderForVendor(StoreOrderId, java.security.Principal)}
   */
  @Test
  @Sql("read-orders-by-vendor-email.sql")
  void shouldReturnOrderVendorDetailsComposite_whenOrderForVendor_givenStoreOrderId() {
    // given
    StoreOrderId givenStoreOrderId = new StoreOrderId(1);

    CustomerWithAddressComposite expectedCustomerWithAddressComposite =
        getCustomerWithAddressComposite();

    LocalDateTime expectedDate = LocalDateTime.of(LocalDate.of(2024, 8, 17), LocalTime.MIN);

    DeliveryComposite expectedDeliveryComposite = getExpectedDeliveryOption();

    OrderItemComposite expectedOrderItemVendorComposite = getOrderItemVendorComposite();
    OrderVendorDetailsComposite expected =
        new OrderVendorDetailsComposite(
            new StoreOrderId(1),
            new EntityVersion(1),
            new OrderDateTime(expectedDate),
            PENDING,
            List.of(CONFIRMED, CANCELLED),
            new StoreOrderDescription("Store order description"),
            expectedCustomerWithAddressComposite,
            expectedDeliveryComposite,
            List.of(expectedOrderItemVendorComposite),
            new StoreOrderStoreId(1),
            StoreOrderPrice.of("110.01"));

    // when

    Response actual = api().get("/orders/{id}/for-vendor", givenStoreOrderId);

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .as(OrderVendorDetailsComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expected);
  }

  private CustomerWithAddressComposite getCustomerWithAddressComposite() {

    AddressProjection defaultCustomerAddress = getDefaultCustomerAddress();

    return new CustomerWithAddressComposite(
        new CustomerId(1),
        new CustomerName("User"),
        new CustomerPhoneNumber(1111111),
        new CustomerEmail("test@gmail.com"),
        defaultCustomerAddress,
        new EntityVersion(1));
  }
}
