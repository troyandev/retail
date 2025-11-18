package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import java.math.BigDecimal;
import java.math.RoundingMode;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemPrice(
    @JsonValue @Digits(integer = 4, fraction = 2) @Column(name = "price") BigDecimal value)
    implements DomainAttribute {

  public static OrderItemPrice of(String value) {
    return new OrderItemPrice(new BigDecimal(value));
  }

  public static OrderItemPrice calculate(
      OrderItemQuantity quantity, ProductOfferPrice productOfferPrice) {
    return new OrderItemPrice(
        quantity.value().multiply(productOfferPrice.value()).setScale(2, RoundingMode.HALF_UP));
  }
}
