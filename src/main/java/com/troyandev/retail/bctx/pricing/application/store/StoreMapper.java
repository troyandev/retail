package com.troyandev.retail.bctx.pricing.application.store;

import static org.mapstruct.NullValueCheckStrategy.ALWAYS;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = ALWAYS)
public interface StoreMapper extends ApplicationMapper {

  StoreMapper INSTANCE = Mappers.getMapper(StoreMapper.class);

  @Mapping(source = "store.id", target = "id")
  @Mapping(source = "store.description", target = "description")
  @Mapping(source = "store.name", target = "name")
  @Mapping(source = "vendor.id", target = "vendorId")
  @Mapping(source = "vendor.name", target = "vendorName")
  @Mapping(source = "vendor.email", target = "vendorEmail")
  @Mapping(source = "vendor.phoneNumber", target = "vendorPhoneNumber")
  @Mapping(source = "address", target = "storeAddress")
  @Mapping(source = "imageUrl", target = "imageUrl")
  @Mapping(source = "store.phoneNumber", target = "phoneNumber")
  @Mapping(source = "store.version", target = "version")
  @Mapping(source = "store.active", target = "active")
  @Mapping(source = "store.imageKey", target = "imageKey")
  @Mapping(source = "store.type", target = "type")
  StoreAppComposite toStoreAppComposite(
      StoreProjection store, AddressProjection address, VendorProjection vendor, ImageUrl imageUrl);
}
