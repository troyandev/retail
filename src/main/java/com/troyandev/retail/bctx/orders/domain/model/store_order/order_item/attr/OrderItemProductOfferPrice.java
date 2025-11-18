package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductOfferPrice(
    @Positive
        @JsonValue
        @Column(name = "pricing-product_offer_price")
        @Digits(integer = 4, fraction = 2)
        BigDecimal value)
    implements DomainAttribute {

  public static OrderItemProductOfferPrice of(ProductOfferPrice price) {
    return new OrderItemProductOfferPrice(price.value());
  }

  public static OrderItemProductOfferPrice of(String price) {
    return new OrderItemProductOfferPrice(new BigDecimal(price));
  }
}
