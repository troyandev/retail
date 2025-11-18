package com.troyandev.retail.bctx.ad.application.composite;

import lombok.Builder;

import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record PostWithImageUrlAppComposite(
    PostId id,
    PostTitle title,
    PostBody body,
    ImageKey imageKey,
    PostStatus status,
    EntityVersion version,
    ImageUrl imageUrl,
    PostReadOnly readOnly,
    StoreId storeId,
    StoreName storeName,
    StoreDescription storeDescription)
    implements CompositeApplicationObject {}
