package com.troyandev.retail.bctx.basic.domain.model.address.attr;

import static java.util.Objects.requireNonNull;

import jakarta.persistence.Embeddable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.core.buildingblock.domain.value.DomainValue;

@Embeddable
public record AddressLocation(
    @Valid @NotNull AddressLatitude latitude, @Valid @NotNull AddressLongitude longitude)
    implements DomainValue {

  public AddressLocation(AddressLatitude latitude, AddressLongitude longitude) {
    this.latitude = requireNonNull(latitude);
    this.longitude = requireNonNull(longitude);
  }
}
