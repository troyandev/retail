package com.troyandev.retail.bctx.orders.application.composite.order;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;

public record DeliveryComposite(DeliveryOptionComposite deliveryOption, AddressProjection address)
    implements CompositeApplicationObject {

  public DeliveryComposite(DeliveryOptionComposite deliveryOption) {
    this(deliveryOption, null);
  }
}
