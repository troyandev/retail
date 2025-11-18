package com.troyandev.retail.bctx.pricing.application.product_offer;

import static org.mapstruct.NullValueCheckStrategy.ALWAYS;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.troyandev.retail.bctx.pricing.application.composite.ProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferProjection;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = ALWAYS)
public interface ProductOfferMapper extends ApplicationMapper {

  @Mapping(source = "productOffer.id", target = "productOfferId")
  @Mapping(source = "productOffer.description", target = "productOfferDescription")
  @Mapping(source = "productOffer.price", target = "price")
  @Mapping(source = "imageUrl", target = "imageUrl")
  @Mapping(source = "productOffer.imageKey", target = "imageKey")
  @Mapping(source = "vendor.id", target = "vendorId")
  @Mapping(source = "vendor.name", target = "vendorName")
  @Mapping(source = "productOffer.storeId", target = "storeId")
  @Mapping(source = "productOffer.storeName", target = "storeName")
  @Mapping(source = "productOffer.unitId", target = "unitId")
  @Mapping(source = "productOffer.unitName", target = "unitName")
  @Mapping(source = "productOffer.unitDescription", target = "unitDescription")
  @Mapping(source = "productOffer.active", target = "active")
  @Mapping(source = "productOffer.version", target = "version")
  @Mapping(source = "productOffer.readOnly", target = "readOnly")
  @Mapping(source = "productOffer.productName", target = "productName")
  @Mapping(source = "productOffer.productDescription", target = "productDescription")
  ProductOfferComposite toProductOfferAppComposite(
      ProductOfferProjection productOffer, VendorProjection vendor, ImageUrl imageUrl);
}
