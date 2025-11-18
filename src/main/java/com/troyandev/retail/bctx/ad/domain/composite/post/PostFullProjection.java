package com.troyandev.retail.bctx.ad.domain.composite.post;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record PostFullProjection(
    PostId id,
    PostTitle title,
    PostBody body,
    ImageKey imageKey,
    PostStatus status,
    PostReadOnly readOnly,
    PostStoreId storeId,
    EntityVersion version)
    implements CompositeDomainObject {

  @QueryProjection
  public PostFullProjection(
      PostId id,
      PostTitle title,
      PostBody body,
      ImageKey imageKey,
      PostStatus status,
      PostReadOnly readOnly,
      PostStoreId storeId,
      Integer version) {
    this(id, title, body, imageKey, status, readOnly, storeId, new EntityVersion(version));
  }
}
