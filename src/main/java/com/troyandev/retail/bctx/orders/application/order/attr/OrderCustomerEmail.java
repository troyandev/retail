package com.troyandev.retail.bctx.orders.application.order.attr;

import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.core.buildingblock.application.ApplicationAttribute;

public record OrderCustomerEmail(@Email @JsonValue String value) implements ApplicationAttribute {

  public CustomerEmail toCustomerEmail() {
    return new CustomerEmail(value);
  }
}
