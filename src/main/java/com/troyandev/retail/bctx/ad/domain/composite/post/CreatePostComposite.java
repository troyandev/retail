package com.troyandev.retail.bctx.ad.domain.composite.post;

import lombok.Builder;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record CreatePostComposite(
    @Valid @NotNull PostTitle title,
    @Valid @NotNull PostBody body,
    @Valid ImageKey imageKey,
    @Valid @NotNull PostStoreId storeId,
    @Valid @Nullable PostStatus status)
    implements CompositeDomainObject {}
