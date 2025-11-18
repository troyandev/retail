package com.troyandev.retail.bctx.ad.application.post;

import static org.mapstruct.NullValueCheckStrategy.ALWAYS;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.domain.composite.post.PostFullProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationMapper;

@Mapper(componentModel = "spring", nullValueCheckStrategy = ALWAYS)
public interface PostMapper extends ApplicationMapper {

  @Mapping(source = "post.id", target = "id")
  @Mapping(source = "post.title", target = "title")
  @Mapping(source = "post.body", target = "body")
  @Mapping(source = "post.imageKey", target = "imageKey")
  @Mapping(source = "post.status", target = "status")
  @Mapping(source = "post.version", target = "version")
  @Mapping(source = "imageUrl", target = "imageUrl")
  @Mapping(source = "post.readOnly", target = "readOnly")
  @Mapping(source = "store.id", target = "storeId")
  @Mapping(source = "store.name", target = "storeName")
  @Mapping(source = "store.description", target = "storeDescription")
  PostWithImageUrlAppComposite toPostWithImageUrlAppComposite(
      PostFullProjection post, ImageUrl imageUrl, StoreProjection store);
}
