package com.troyandev.retail.bctx.ad.domain.model.post;

import static com.troyandev.retail.bctx.ad.domain.model.post.QPost.post;
import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.PUBLISHED;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.querydsl.jpa.JPQLQuery;
import com.troyandev.retail.bctx.ad.domain.composite.post.PostFullProjection;
import com.troyandev.retail.bctx.ad.domain.composite.post.QPostFullProjection;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class PostRepository extends AbstractDomainRepository<Post, PostId> {

  PostRepository() {
    super(post, post.id);
  }

  public List<PostFullProjection> list() {
    return select(
            new QPostFullProjection(
                post.id,
                post.title,
                post.body,
                post.imageKey,
                post.status,
                post.readOnly,
                post.storeId,
                post.version))
        .fetch();
  }

  public List<PostFullProjection> listByStatus(PostStatus status) {
    return getPostsByStatusQuery(status).fetch();
  }

  public List<PostFullProjection> listByStoreAndStatus(PostStoreId storeId, PostStatus status) {
    JPQLQuery<PostFullProjection> selectPostQuery = getPostsByStatusQuery(status);
    return selectPostQuery.where(post.storeId.eq(storeId)).fetch();
  }

  public List<PostFullProjection> listByStore(PostStoreId storeId) {
    return select(
            new QPostFullProjection(
                post.id,
                post.title,
                post.body,
                post.imageKey,
                post.status,
                post.readOnly,
                post.storeId,
                post.version))
        .where(post.storeId.eq(storeId))
        .fetch();
  }

  private JPQLQuery<PostFullProjection> getPostsByStatusQuery(PostStatus status) {
    return select(
            new QPostFullProjection(
                post.id,
                post.title,
                post.body,
                post.imageKey,
                post.status,
                post.readOnly,
                post.storeId,
                post.version))
        .where(post.status.eq(status));
  }

  public List<PostFullProjection> listPublished() {
    return getPublishedPostsQuery().fetch();
  }

  public List<PostFullProjection> listPublishedByStore(PostStoreId storeId) {
    JPQLQuery<PostFullProjection> selectPostQuery = getPublishedPostsQuery();
    selectPostQuery.where(post.storeId.eq(storeId));
    return selectPostQuery.fetch();
  }

  private JPQLQuery<PostFullProjection> getPublishedPostsQuery() {
    return select(
            new QPostFullProjection(
                post.id,
                post.title,
                post.body,
                post.imageKey,
                post.status,
                post.readOnly,
                post.storeId,
                post.version))
        .where(post.status.eq(PUBLISHED));
  }

  public PostFullProjection findPostDetailsById(PostId postId) {
    return checkExistent(
        select(
                new QPostFullProjection(
                    post.id,
                    post.title,
                    post.body,
                    post.imageKey,
                    post.status,
                    post.readOnly,
                    post.storeId,
                    post.version))
            .where(post.id.eq(postId))
            .fetchOne(),
        postId);
  }
}
