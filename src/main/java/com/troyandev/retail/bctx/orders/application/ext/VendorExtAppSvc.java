package com.troyandev.retail.bctx.orders.application.ext;

import com.troyandev.retail.bctx.orders.application.order.attr.OrderVendorEmail;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface VendorExtAppSvc extends ApplicationExternalService {

  public StoreOrderVendorId getVendorIdByEmail(OrderVendorEmail email);
}
