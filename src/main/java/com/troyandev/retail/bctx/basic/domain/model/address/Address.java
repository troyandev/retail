package com.troyandev.retail.bctx.basic.domain.model.address;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.annotation.Nullable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "address", schema = "basic")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Address extends AuditDomainEntity {

  @EmbeddedId private AddressId id;

  private AddressCountry country;

  private AddressCity city;

  private AddressPostalCode postalCode;

  private AddressLine1 addressLine1;

  @Nullable private AddressLine2 addressLine2;

  @Nullable private AddressLocation location;

  Address(
      AddressCountry country,
      AddressCity city,
      AddressPostalCode postalCode,
      AddressLine1 addressLine1,
      AddressLine2 addressLine2,
      AddressLocation location) {
    this.country = requireNonNull(country);
    this.city = requireNonNull(city);
    this.postalCode = requireNonNull(postalCode);
    this.addressLine1 = requireNonNull(addressLine1);
    this.addressLine2 = addressLine2;
    this.location = location;
  }
}
