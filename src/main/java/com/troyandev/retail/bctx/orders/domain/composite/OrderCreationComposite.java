package com.troyandev.retail.bctx.orders.domain.composite;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record OrderCreationComposite(
    @Valid @Nullable OrderDescription description,
    @Valid @NotEmpty List<StoreOrderCreationComposite> items,
    @Valid @Nullable AddressCreationComposite addressCreationComposite)
    implements CompositeDomainObject {

  public OrderCreationComposite(List<StoreOrderCreationComposite> items) {
    this(null, items, null);
  }
}
