package com.troyandev.retail.bctx.ad.domain.composite.post;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record UpdatePostComposite(
    @Valid @NotNull PostId id,
    @Valid @NotNull PostTitle title,
    @Valid PostBody body,
    @Valid ImageKey imageKey,
    @Valid @NotNull PostStoreId storeId,
    @Valid @NotNull PostStatus status,
    @Valid @NotNull EntityVersion version)
    implements CompositeDomainObject {}
