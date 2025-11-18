package com.troyandev.retail.bctx.pricing.application.store;

import lombok.Builder;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record StoreAppComposite(
    StoreId id,
    StoreName name,
    StoreDescription description,
    VendorId vendorId,
    VendorName vendorName,
    VendorEmail vendorEmail,
    VendorPhoneNumber vendorPhoneNumber,
    AddressProjection storeAddress,
    ImageUrl imageUrl,
    ImageKey imageKey,
    StorePhoneNumber phoneNumber,
    EntityVersion version,
    StoreActive active,
    StoreType type)
    implements CompositeApplicationObject {}
