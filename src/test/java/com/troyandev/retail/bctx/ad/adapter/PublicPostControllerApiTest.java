package com.troyandev.retail.bctx.ad.adapter;

import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.PUBLISHED;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class PublicPostControllerApiTest extends AbstractApiTest {

  @Test
  @Sql(scripts = "read-post-details.sql")
  void shouldReturnPost_whenGetPostDetails_givenPostId() {
    // given
    PostId givenPostId = new PostId(1);

    PostWithImageUrlAppComposite expectedPost =
        PostWithImageUrlAppComposite.builder()
            .id(new PostId(1))
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .status(PUBLISHED)
            .readOnly(PostReadOnly.TRUE)
            .storeId(new StoreId(1))
            .storeName(new StoreName("fruity"))
            .storeDescription(new StoreDescription("Fruit store description"))
            .version(new EntityVersion(1))
            .build();

    // when
    Response actual = api().get("/ad/public/posts/{id}", givenPostId);

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .as(PostWithImageUrlAppComposite.class)
        .isEqualTo(expectedPost);
  }

  @Test
  @Sql(scripts = "read-all-published-posts.sql")
  void shouldReturnAllPosts_whenGetPosts_givenExistingPosts() {
    // given
    PostWithImageUrlAppComposite expectedPost =
        PostWithImageUrlAppComposite.builder()
            .id(new PostId(1))
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .status(PUBLISHED)
            .readOnly(PostReadOnly.TRUE)
            .storeId(new StoreId(1))
            .storeName(new StoreName("fruity"))
            .storeDescription(new StoreDescription("Fruit store description"))
            .version(new EntityVersion(1))
            .build();

    // when
    Response actual = api().get("/ad/public/posts");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(PostWithImageUrlAppComposite.class)
        .isEqualTo(List.of(expectedPost));
  }

  @Test
  @Sql(scripts = "read-all-published-posts-by-store.sql")
  void shouldReturnPublishedPostsForStore_whenGetPublishedPosts_givenStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostWithImageUrlAppComposite expectedPost =
        PostWithImageUrlAppComposite.builder()
            .id(new PostId(1))
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .status(PUBLISHED)
            .readOnly(PostReadOnly.TRUE)
            .storeId(new StoreId(1))
            .storeName(new StoreName("fruity"))
            .storeDescription(new StoreDescription("Fruit store description"))
            .version(new EntityVersion(1))
            .build();

    // when
    Response actual = api().param("store_id", givenStoreId).get("/ad/public/posts");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(PostWithImageUrlAppComposite.class)
        .isEqualTo(List.of(expectedPost));
  }
}
