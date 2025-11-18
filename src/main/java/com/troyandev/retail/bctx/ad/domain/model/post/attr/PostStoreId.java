package com.troyandev.retail.bctx.ad.domain.model.post.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record PostStoreId(@Column(name = "pricing-store_id") @JsonValue @Positive Integer value)
    implements DomainEntityId {

  public StoreId toStoreId() {
    return new StoreId(value);
  }
}
