package com.troyandev.retail.bctx.pricing.application.composite;

import lombok.Builder;

import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferReadOnly;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record ProductOfferComposite(
    ProductOfferId productOfferId,
    VendorId vendorId,
    ProductOfferProductId productId,
    VendorName vendorName,
    StoreId storeId,
    StoreName storeName,
    ProductOfferProductName productName,
    ProductOfferProductDescription productDescription,
    ProductOfferDescription productOfferDescription,
    ProductOfferPrice price,
    ImageKey imageKey,
    ImageUrl imageUrl,
    ProductUnitId unitId,
    ProductUnitName unitName,
    ProductUnitDescription unitDescription,
    ProductOfferActive active,
    EntityVersion version,
    ProductOfferReadOnly readOnly)
    implements CompositeApplicationObject {}
