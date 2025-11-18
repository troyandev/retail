package com.troyandev.retail.bctx.orders.domain.model.order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderCustomerId(@Column(name = "customer-customer_id") @JsonValue Integer value)
    implements DomainAttribute {

  public CustomerId toCustomerId() {
    return new CustomerId(value);
  }

  public static OrderCustomerId fromCustomerId(CustomerId customerId) {
    return customerId == null ? null : new OrderCustomerId(customerId.value());
  }

  public boolean equals(CustomerId customerId) {
    return customerId.equals(toCustomerId());
  }
}
