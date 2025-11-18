package com.troyandev.retail.bctx.orders.application.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.DeliveryOptionComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.OrderItemComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.customer.OrderCustomerDetailsComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.customer.StoreOrderForCustomerComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.vendor.OrderVendorDetailsComposite;
import com.troyandev.retail.bctx.orders.application.ext.CustomerExtAppSvc;
import com.troyandev.retail.bctx.orders.application.ext.PricingExtAppSvc;
import com.troyandev.retail.bctx.orders.application.ext.VendorExtAppSvc;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderCustomerEmail;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderVendorEmail;
import com.troyandev.retail.bctx.orders.domain.composite.OrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.composite.OrderDateAndCustomerIdProjection;
import com.troyandev.retail.bctx.orders.domain.ext.BasicExtAppSvc;
import com.troyandev.retail.bctx.orders.domain.model.order.Order;
import com.troyandev.retail.bctx.orders.domain.model.order.OrderFactory;
import com.troyandev.retail.bctx.orders.domain.model.order.OrderRepository;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrderRepository;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDelivery;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.OrderItem;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppComposite;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class OrderAppSvc implements ApplicationService {

  private final PricingExtAppSvc pricingExtAppSvc;
  private final CustomerExtAppSvc customerExtAppService;
  private final VendorExtAppSvc vendorExtAppSvc;
  private final BasicExtAppSvc basicExtAppSvc;

  private final OrderRepository orderRepository;
  private final OrderFactory orderFactory;
  private final StoreOrderRepository storeOrderRepository;

  OrderAppSvc(
      OrderRepository orderRepository,
      PricingExtAppSvc pricingExtAppSvc,
      CustomerExtAppSvc customerExtAppService,
      VendorExtAppSvc vendorExtAppSvc,
      OrderFactory orderFactory,
      StoreOrderRepository storeOrderRepository,
      BasicExtAppSvc basicExtAppSvc) {
    this.orderRepository = orderRepository;
    this.pricingExtAppSvc = pricingExtAppSvc;
    this.customerExtAppService = customerExtAppService;
    this.vendorExtAppSvc = vendorExtAppSvc;
    this.orderFactory = orderFactory;
    this.storeOrderRepository = storeOrderRepository;
    this.basicExtAppSvc = basicExtAppSvc;
  }

  public List<OrderCustomerDetailsComposite> listOrdersByCustomer(
      OrderCustomerEmail customerEmail) {
    OrderCustomerId customerId = customerExtAppService.getCustomerIdByEmail(customerEmail);

    List<OrderId> listOrdersByCustomerId = orderRepository.listOrdersByCustomerId(customerId);

    List<OrderCustomerDetailsComposite> result = new ArrayList<>(listOrdersByCustomerId.size());

    for (OrderId orderId : listOrdersByCustomerId) {
      Order order = orderRepository.findById(orderId);

      List<StoreOrderForCustomerComposite> storeOrders =
          getStoreOrderForCustomer(order.getStoreOrders());

      OrderCustomerDetailsComposite orderCustomerDetailsComposite =
          new OrderCustomerDetailsComposite(
              orderId,
              order.getOrderDate(),
              order.getStatus(),
              order.getDescription(),
              storeOrders,
              order.getPrice());

      result.add(orderCustomerDetailsComposite);
    }

    return result;
  }

  private List<StoreOrderForCustomerComposite> getStoreOrderForCustomer(
      List<StoreOrder> storeOrders) {

    List<StoreAppComposite> storeDetails =
        pricingExtAppSvc.getStoreDetails(storeOrders.stream().map(StoreOrder::getStoreId).toList());

    Map<StoreOrderStoreId, StoreAppComposite> storeDetailsMap =
        storeDetails.stream()
            .collect(Collectors.toMap(key -> StoreOrderStoreId.from(key.id()), v -> v));

    List<StoreOrderForCustomerComposite> result = new ArrayList<>(storeOrders.size());

    for (StoreOrder storeOrder : storeOrders) {
      result.add(getStoreOrderForCustomer(storeOrder, storeDetailsMap));
    }

    return result;
  }

  private StoreOrderForCustomerComposite getStoreOrderForCustomer(
      StoreOrder storeOrder, Map<StoreOrderStoreId, StoreAppComposite> storeDetailsMap) {

    List<OrderItemComposite> orderItemComposites =
        getOrderItemCompositeList(storeOrder.getOrderItems());

    StoreAppComposite storeAppComposite = storeDetailsMap.get(storeOrder.getStoreId());

    DeliveryComposite delivery = getDelivery(storeOrder);

    return new StoreOrderForCustomerComposite(
        storeOrder.getStoreId(),
        storeOrder.getStatus(),
        storeAppComposite.name(),
        storeAppComposite.storeAddress(),
        storeAppComposite.vendorEmail(),
        storeAppComposite.vendorPhoneNumber(),
        delivery,
        orderItemComposites,
        storeOrder.getPrice());
  }

  private List<OrderItemComposite> getOrderItemCompositeList(List<OrderItem> orderItems) {

    List<OrderItemComposite> result = new ArrayList<>(orderItems.size());

    for (OrderItem orderItem : orderItems) {

      OrderItemComposite orderItemComposite = getOrderItemComposite(orderItem);
      result.add(orderItemComposite);
    }

    return result;
  }

  private OrderItemComposite getOrderItemComposite(OrderItem orderItem) {

    return new OrderItemComposite(
        orderItem.getId(),
        orderItem.getQuantity(),
        orderItem.getProductId(),
        orderItem.getProductName(),
        orderItem.getProductDescription(),
        orderItem.getProductOfferId(),
        orderItem.getProductOfferDescription(),
        orderItem.getOfferPrice(),
        orderItem.getProductUnitName(),
        orderItem.getProductUnitDescription(),
        orderItem.getPrice());
  }

  public List<OrderVendorDetailsComposite> listOrdersByVendor(OrderVendorEmail vendorEmail) {

    StoreOrderVendorId vendorId = vendorExtAppSvc.getVendorIdByEmail(vendorEmail);

    List<StoreOrderId> storeOrderIds = orderRepository.listOrdersByProductOfferIds(vendorId);

    List<OrderVendorDetailsComposite> vendorOrders = new ArrayList<>();

    for (StoreOrderId storeOrderId : storeOrderIds) {
      StoreOrder storeOrder = storeOrderRepository.findById(storeOrderId);
      OrderVendorDetailsComposite vendorOrder = getVendorOrder(storeOrder);
      vendorOrders.add(vendorOrder);
    }

    return vendorOrders;
  }

  private OrderVendorDetailsComposite getVendorOrder(StoreOrder storeOrder) {

    OrderDateAndCustomerIdProjection orderDateTimeAndCustomerId =
        orderRepository.getOrderDateAndCustomerId(storeOrder.getId());

    List<OrderItem> orderItems = storeOrder.getOrderItems();

    CustomerWithAddressComposite customerWithAddress =
        customerExtAppService.getCustomerWithAddress(orderDateTimeAndCustomerId.customerId());

    DeliveryComposite delivery = getDelivery(storeOrder);

    List<OrderItemComposite> vendorOrderItems =
        orderItems.stream().map(this::getOrderItemComposite).toList();
    return new OrderVendorDetailsComposite(
        storeOrder.getId(),
        storeOrder.getVersion(),
        orderDateTimeAndCustomerId.orderDateTime(),
        storeOrder.getStatus(),
        storeOrder.getAvailableStatuses(),
        storeOrder.getDescription(),
        customerWithAddress,
        delivery,
        vendorOrderItems,
        storeOrder.getStoreId(),
        storeOrder.getPrice());
  }

  private DeliveryComposite getDelivery(StoreOrder storeOrder) {

    DeliveryComposite deliveryComposite;
    StoreOrderDelivery storeOrderDelivery = storeOrder.getDelivery();

    DeliveryOptionComposite deliveryOption =
        new DeliveryOptionComposite(
            storeOrderDelivery.optionId(),
            storeOrderDelivery.name(),
            storeOrderDelivery.description(),
            storeOrderDelivery.price());

    if (storeOrder.getDelivery().addressId() != null) {
      AddressProjection deliveryAddress =
          basicExtAppSvc.getAddress(storeOrder.getDelivery().addressId());
      deliveryComposite = new DeliveryComposite(deliveryOption, deliveryAddress);
    } else {
      deliveryComposite = new DeliveryComposite(deliveryOption);
    }

    return deliveryComposite;
  }

  public OrderId create(OrderCreationComposite request, OrderCustomerEmail customerEmail) {

    OrderCustomerId customerId = customerExtAppService.getCustomerIdByEmail(customerEmail);

    Order order = orderFactory.createOrder(request, customerId);

    setProductOffersAsReadOnly(order);

    orderRepository.save(order);
    return order.getId();
  }

  private void setProductOffersAsReadOnly(Order order) {
    List<OrderItemProductOfferId> productOfferIds =
        order.getStoreOrders().stream()
            .map(StoreOrder::getOrderItems)
            .flatMap(List::stream)
            .map(OrderItem::getProductOfferId)
            .toList();
    pricingExtAppSvc.setProductOffersReadOnly(productOfferIds);
  }

  public void changeStoreOrderStatus(
      ChangeStoreOrderStatusRequest request, OrderVendorEmail vendorEmail) {

    StoreOrderId storeOrderId = request.storeOrderId();

    StoreOrder storeOrder = storeOrderRepository.findById(storeOrderId, request.version());

    checkIfUserIsOwnerForStoreOrder(vendorEmail, storeOrder);

    storeOrder.changeStatus(request.status());
  }

  private void checkIfUserIsOwnerForStoreOrder(
      OrderVendorEmail vendorEmail, StoreOrder storeOrder) {
    StoreOrderVendorId vendorIdByEmail = vendorExtAppSvc.getVendorIdByEmail(vendorEmail);

    if (!storeOrder.getVendorId().equals(vendorIdByEmail)) {
      throw new ValidationException("User is not the owner of OrderStore");
    }
  }

  public OrderVendorDetailsComposite getOrderForVendor(
      StoreOrderId storeOrderId, OrderVendorEmail vendorEmail) {

    StoreOrder storeOrder = storeOrderRepository.findById(storeOrderId);

    checkIfUserIsOwnerForStoreOrder(vendorEmail, storeOrder);

    return getVendorOrder(storeOrder);
  }
}
