package com.troyandev.retail.bctx.product.application.product;

import static org.mapstruct.NullValueCheckStrategy.ALWAYS;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = ALWAYS)
public interface ProductMapper extends ApplicationMapper {

  @Mapping(source = "composite.id", target = "id")
  @Mapping(source = "composite.name", target = "name")
  @Mapping(source = "composite.description", target = "description")
  @Mapping(source = "composite.imageKey", target = "imageKey")
  @Mapping(source = "imageUrl", target = "imageUrl")
  ProductWithImageUrlAppComposite toProductAppComposite(
      ProductFullProjection composite, ImageUrl imageUrl);
}
