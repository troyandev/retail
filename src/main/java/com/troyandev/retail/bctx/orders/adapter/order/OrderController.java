package com.troyandev.retail.bctx.orders.adapter.order;

import java.security.Principal;
import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.orders.application.composite.order.customer.OrderCustomerDetailsComposite;
import com.troyandev.retail.bctx.orders.application.composite.order.vendor.OrderVendorDetailsComposite;
import com.troyandev.retail.bctx.orders.application.order.ChangeStoreOrderStatusRequest;
import com.troyandev.retail.bctx.orders.application.order.OrderAppSvc;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderCustomerEmail;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderVendorEmail;
import com.troyandev.retail.bctx.orders.domain.composite.OrderCreationComposite;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/orders")
public class OrderController implements ApiController {

  private final OrderAppSvc orderAppSvc;

  OrderController(OrderAppSvc orderAppSvc) {
    this.orderAppSvc = orderAppSvc;
  }

  @GetMapping("/for-customer")
  public List<OrderCustomerDetailsComposite> listAllOrdersByCustomer(Principal principal) {
    OrderCustomerEmail customerEmail = new OrderCustomerEmail(principal.getName());
    return orderAppSvc.listOrdersByCustomer(customerEmail);
  }

  @GetMapping("/for-vendor")
  public List<OrderVendorDetailsComposite> listAllOrdersByVendor(Principal principal) {
    OrderVendorEmail vendorEmail = new OrderVendorEmail(principal.getName());
    return orderAppSvc.listOrdersByVendor(vendorEmail);
  }

  @GetMapping("/{id}/for-vendor")
  public OrderVendorDetailsComposite orderForVendor(
      @Valid @PathVariable StoreOrderId id, Principal principal) {
    OrderVendorEmail vendorEmail = new OrderVendorEmail(principal.getName());
    return orderAppSvc.getOrderForVendor(id, vendorEmail);
  }

  @PostMapping
  @Transactional
  public OrderId createOrder(
      @Valid @RequestBody OrderCreationComposite request, Principal principal) {

    return orderAppSvc.create(request, new OrderCustomerEmail(principal.getName()));
  }

  @PostMapping("/store-order/change-status")
  @Transactional
  public void changeStoreOrderStatus(
      @Valid @RequestBody ChangeStoreOrderStatusRequest request, Principal principal) {
    orderAppSvc.changeStoreOrderStatus(request, new OrderVendorEmail(principal.getName()));
  }
}
