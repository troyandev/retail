package com.troyandev.retail.bctx.orders.domain.ext;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDeliveryAddressId;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface BasicExtAppSvc extends ApplicationExternalService {

  AddressId addAddress(AddressCreationComposite addressCreationComposite);

  AddressProjection getAddress(StoreOrderDeliveryAddressId storeOrderDeliveryAddressId);
}
