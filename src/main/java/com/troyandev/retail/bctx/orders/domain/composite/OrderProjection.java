package com.troyandev.retail.bctx.orders.domain.composite;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record OrderProjection(
    OrderId id,
    OrderCustomerId customerId,
    OrderDateTime orderDate,
    OrderStatus status,
    OrderDescription description)
    implements CompositeDomainObject {

  @QueryProjection
  public OrderProjection(//NOSONAR
      OrderId id,
      OrderCustomerId customerId,
      OrderDateTime orderDate,
      OrderStatus status,
      OrderDescription description) {
    this.id = id;
    this.customerId = customerId;
    this.orderDate = orderDate;
    this.status = status;
    this.description = description;
  }
}
