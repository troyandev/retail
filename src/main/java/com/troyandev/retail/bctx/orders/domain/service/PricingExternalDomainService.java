package com.troyandev.retail.bctx.orders.domain.service;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.core.buildingblock.domain.DomainExternalService;

public interface PricingExternalDomainService extends DomainExternalService {

  DeliveryOptionProjection getDeliveryOption(StoreOrderDeliveryOptionId deliveryOptionId);
}
