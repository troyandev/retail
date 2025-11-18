package com.troyandev.retail.bctx.orders.adapter.ext;

import java.util.List;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.adapter.address.AddressController;
import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.customer.adapter.customer.CustomerController;
import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.orders.application.ext.CustomerExtAppSvc;
import com.troyandev.retail.bctx.orders.application.ext.PricingExtAppSvc;
import com.troyandev.retail.bctx.orders.application.ext.VendorExtAppSvc;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderCustomerEmail;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderVendorEmail;
import com.troyandev.retail.bctx.orders.domain.ext.BasicExtAppSvc;
import com.troyandev.retail.bctx.orders.domain.ext.PricingExtDomainService;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryAddressId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryOptionId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.orders.domain.service.PricingExternalDomainService;
import com.troyandev.retail.bctx.pricing.adapter.InternalPricingController;
import com.troyandev.retail.bctx.pricing.adapter.delivery_option.DeliveryOptionController;
import com.troyandev.retail.bctx.pricing.adapter.store.StoreController;
import com.troyandev.retail.bctx.pricing.application.product_offer.SetProductOffersReadOnlyRequest;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.bctx.vendor.adapter.vendor.VendorController;

@Service
public class OrdersExtSvcImpl
    implements PricingExtAppSvc,
        PricingExtDomainService,
        VendorExtAppSvc,
        CustomerExtAppSvc,
        BasicExtAppSvc,
        PricingExternalDomainService {

  private final CustomerController customerController;
  private final VendorController vendorController;
  private final StoreController storeController;
  private final AddressController addressController;
  private final DeliveryOptionController deliveryOptionController;
  private final InternalPricingController internalPricingController;

  OrdersExtSvcImpl(
      CustomerController customerController,
      InternalPricingController internalPricingController,
      VendorController vendorController,
      StoreController storeController,
      AddressController addressController,
      DeliveryOptionController deliveryOptionController) {
    this.customerController = customerController;
    this.internalPricingController = internalPricingController;
    this.vendorController = vendorController;
    this.storeController = storeController;
    this.addressController = addressController;
    this.deliveryOptionController = deliveryOptionController;
  }

  @Override
  public OrderCustomerId getCustomerIdByEmail(OrderCustomerEmail email) {
    return OrderCustomerId.fromCustomerId(
        customerController.getCustomerIdByEmail(email.toCustomerEmail()));
  }

  @Override
  public StoreOrderVendorId getVendorIdByEmail(OrderVendorEmail email) {
    return StoreOrderVendorId.from(vendorController.getVendorIdByEmail(email.toVendorEmail()));
  }

  @Override
  public ProductOfferForOrderProjection getProductOfferVendorStoreIds(
      OrderItemProductOfferId productOfferId) {

    return internalPricingController.getProductOfferVendorIds(productOfferId.toProductOfferId());
  }

  @Override
  public ProductOfferForOrderComposite getProductOfferForOrder(
      OrderItemProductOfferId productOfferId) {
    return internalPricingController.getProductOfferForOrder(productOfferId.toProductOfferId());
  }

  @Override
  public CustomerWithAddressComposite getCustomerWithAddress(OrderCustomerId customerId) {
    return customerController.getCustomerWithAddress(customerId.toCustomerId());
  }

  @Override
  public List<StoreAppComposite> getStoreDetails(List<StoreOrderStoreId> ids) {
    return storeController.listByIds(ids.stream().map(StoreOrderStoreId::toStoreId).toList());
  }

  @Override
  public void setProductOffersReadOnly(List<OrderItemProductOfferId> ids) {
    SetProductOffersReadOnlyRequest readOnlyRequest =
        new SetProductOffersReadOnlyRequest(
            ids.stream().map(OrderItemProductOfferId::toProductOfferId).toList());
    internalPricingController.setReadOnly(readOnlyRequest);
  }

  @Override
  public AddressId addAddress(AddressCreationComposite addressCreationComposite) {
    return addressController.addAddress(addressCreationComposite);
  }

  @Override
  public DeliveryOptionProjection getDeliveryOption(StoreOrderDeliveryOptionId deliveryOptionId) {
    return deliveryOptionController.getDeliveryOptionById(deliveryOptionId.toDeliveryOptionId());
  }

  @Override
  public AddressProjection getAddress(StoreOrderDeliveryAddressId storeOrderDeliveryAddressId) {
    return addressController.getAddress(storeOrderDeliveryAddressId.toAddressId());
  }
}
