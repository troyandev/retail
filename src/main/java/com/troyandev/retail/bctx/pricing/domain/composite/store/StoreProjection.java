package com.troyandev.retail.bctx.pricing.domain.composite.store;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

public record StoreProjection(
    StoreId id,
    StoreName name,
    StoreDescription description,
    StoreActive active,
    ImageKey imageKey,
    StoreVendorId vendorId,
    StoreAddressId addressId,
    StorePhoneNumber phoneNumber,
    StoreType type,
    EntityVersion version)
    implements CompositeDomainObject {

  @QueryProjection
  public StoreProjection(
      StoreId id,
      StoreName name,
      StoreDescription description, // NOSONAR
      StoreActive active,
      ImageKey imageKey,
      StoreVendorId vendorId,
      StoreAddressId addressId,
      StorePhoneNumber phoneNumber,
      StoreType type,
      Integer version) {
    this(
        id,
        name,
        description,
        active,
        imageKey,
        vendorId,
        addressId,
        phoneNumber,
        type,
        new EntityVersion(version));
  }
}
