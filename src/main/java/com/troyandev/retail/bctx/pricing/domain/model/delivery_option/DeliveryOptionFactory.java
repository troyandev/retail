package com.troyandev.retail.bctx.pricing.domain.model.delivery_option;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.CreateDeliveryOptionComposite;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class DeliveryOptionFactory implements DomainFactory {

  DeliveryOptionFactory() {
    // default
  }

  public DeliveryOption create(CreateDeliveryOptionComposite request) {
    return new DeliveryOption(request.name(), request.description(), request.price());
  }
}
