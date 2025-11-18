package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import static java.util.Objects.requireNonNull;

import lombok.Builder;

import jakarta.annotation.Nullable;
import jakarta.persistence.Embeddable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.domain.value.DomainValue;

@Embeddable
@Builder
public record StoreOrderDelivery(
    @Valid @NotNull StoreOrderDeliveryOptionId optionId,
    @Valid @Nullable StoreOrderDeliveryAddressId addressId,
    @Valid @Nullable StoreOrderDeliveryDescription description,
    @Valid @NotNull StoreOrderDeliveryName name,
    @Valid @NotNull StoreOrderDeliveryPrice price)
    implements DomainValue {

  public StoreOrderDelivery(
      StoreOrderDeliveryOptionId optionId,
      StoreOrderDeliveryAddressId addressId,
      StoreOrderDeliveryDescription description,
      StoreOrderDeliveryName name,
      StoreOrderDeliveryPrice price) {
    this.optionId = requireNonNull(optionId);
    this.addressId = addressId;
    this.description = description;
    this.name = requireNonNull(name);
    this.price = requireNonNull(price);
  }
}
