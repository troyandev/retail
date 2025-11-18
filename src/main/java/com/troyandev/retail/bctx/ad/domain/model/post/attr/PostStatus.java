package com.troyandev.retail.bctx.ad.domain.model.post.attr;

import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

public enum PostStatus implements DomainAttribute {

  /** The post has been published and is visible to users. */
  PUBLISHED,

  /** The post is unpublished and not visible to users. */
  UNPUBLISHED
}
