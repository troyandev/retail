package com.troyandev.retail.bctx.orders.application.ext;

import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.orders.application.order.attr.OrderCustomerEmail;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface CustomerExtAppSvc extends ApplicationExternalService {

  public OrderCustomerId getCustomerIdByEmail(OrderCustomerEmail email);

  public CustomerWithAddressComposite getCustomerWithAddress(OrderCustomerId customerId);
}
