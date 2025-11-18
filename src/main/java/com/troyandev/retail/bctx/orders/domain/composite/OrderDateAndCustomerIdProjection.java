package com.troyandev.retail.bctx.orders.domain.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record OrderDateAndCustomerIdProjection(
    OrderDateTime orderDateTime, OrderCustomerId customerId) implements CompositeDomainObject {

  @QueryProjection
  public OrderDateAndCustomerIdProjection(
      OrderDateTime orderDateTime, OrderCustomerId customerId) { // NOSONAR
    this.orderDateTime = orderDateTime;
    this.customerId = customerId;
  }
}
