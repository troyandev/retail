package com.troyandev.retail.bctx.ad.domain.model.post;

import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.UNPUBLISHED;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.ad.domain.composite.post.CreatePostComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class PostFactory implements DomainFactory {

  PostFactory() {
    // default
  }

  public Post create(CreatePostComposite request) {
    PostStatus status = request.status() != null ? request.status() : UNPUBLISHED;
    return new Post(
        request.title(),
        request.body(),
        request.imageKey(),
        status,
        PostReadOnly.FALSE,
        request.storeId());
  }
}
