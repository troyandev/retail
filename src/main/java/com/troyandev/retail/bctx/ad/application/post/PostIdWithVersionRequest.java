package com.troyandev.retail.bctx.ad.application.post;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

@Builder
public record PostIdWithVersionRequest(
    @Valid @NotNull PostId id, @Valid @NotNull EntityVersion version)
    implements CompositeDomainObject {}
