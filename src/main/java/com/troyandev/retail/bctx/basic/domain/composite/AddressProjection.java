package com.troyandev.retail.bctx.basic.domain.composite;

import lombok.Builder;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record AddressProjection(
    AddressId id,
    @Valid @NotNull AddressCountry country,
    @Valid @NotNull AddressCity city,
    @Valid @NotNull AddressPostalCode postalCode,
    @Valid @NotNull AddressLine1 addressLine1,
    @Valid @Nullable AddressLine2 addressLine2,
    @Valid @Nullable AddressLocation location)
    implements CompositeDomainObject {

  @QueryProjection
  public AddressProjection(
      AddressId id,
      AddressCountry country,
      AddressCity city, // NOSONAR
      AddressPostalCode postalCode,
      AddressLine1 addressLine1,
      AddressLine2 addressLine2,
      AddressLocation location) {
    this.id = id;
    this.country = country;
    this.city = city;
    this.postalCode = postalCode;
    this.addressLine1 = addressLine1;
    this.addressLine2 = addressLine2;
    this.location = location;
  }
}
