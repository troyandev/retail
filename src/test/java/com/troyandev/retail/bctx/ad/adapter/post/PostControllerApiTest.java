package com.troyandev.retail.bctx.ad.adapter.post;

import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.springframework.http.HttpStatus.OK;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.application.post.PostIdWithVersionRequest;
import com.troyandev.retail.bctx.ad.domain.composite.post.CreatePostComposite;
import com.troyandev.retail.bctx.ad.domain.composite.post.UpdatePostComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.Post;
import com.troyandev.retail.bctx.ad.domain.model.post.PostRepository;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class PostControllerApiTest extends AbstractApiTest {

  @Autowired private PostRepository postRepository;

  @Test
  @Sql(scripts = "read-all-posts.sql")
  void shouldReturnAllPosts_whenGetPosts_givenExistingPosts() {
    // given
    PostWithImageUrlAppComposite expectedPost = createExpectedTestPost();

    // when
    Response actual = api().param("status", PUBLISHED).get("/ad/posts");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(PostWithImageUrlAppComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(List.of(expectedPost));
  }

  @Test
  @Sql(scripts = "read-all-posts.sql")
  void shouldReturnAllPostsWithGivenStatus_whenGetPostsByStatus_givenPostStatus() {
    // given
    PostWithImageUrlAppComposite expectedPublishedPost = createExpectedTestPost();

    PostWithImageUrlAppComposite expectedUnpublishedPost =
        PostWithImageUrlAppComposite.builder()
            .id(new PostId(2))
            .title(new PostTitle("Draft Post Title"))
            .body(new PostBody("Draft post body content"))
            .storeId(new StoreId(2))
            .storeName(new StoreName("vegetables"))
            .storeDescription(new StoreDescription("Vegetable store description"))
            .status(PostStatus.UNPUBLISHED)
            .readOnly(PostReadOnly.FALSE)
            .version(new EntityVersion(1))
            .build();

    // when
    Response actual = api().get("/ad/posts");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(PostWithImageUrlAppComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(List.of(expectedPublishedPost, expectedUnpublishedPost));
  }

  @Test
  @Sql("create-post.sql")
  void shouldCreatePost_whenCreate_givenCreatePostComposite() {
    // given
    CreatePostComposite givenRequest =
        CreatePostComposite.builder()
            .title(new PostTitle("New Post Title"))
            .body(new PostBody("This is the body of the new post."))
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .storeId(new PostStoreId(1))
            .status(UNPUBLISHED)
            .build();

    Post expectedPost =
        Post.builder()
            .title(new PostTitle("New Post Title"))
            .body(new PostBody("This is the body of the new post."))
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .status(UNPUBLISHED)
            .storeId(new PostStoreId(1))
            .readOnly(PostReadOnly.FALSE)
            .build();

    // when
    Response actual = api().body(givenRequest).post("/ad/posts");

    // then
    PostId postId = ResponseAssert.assertThat(actual).ok().get(PostId.class);
    Post actualPost = postRepository.findById(postId);
    assertThat(actualPost)
        .usingRecursiveComparison()
        .ignoringFields("id", "auditMetaData", "version")
        .isEqualTo(expectedPost);
  }

  @Test
  @Sql(scripts = "update-post.sql")
  void shouldUpdatePost_whenUpdate_givenUpdatePostComposite() {
    // given
    PostId givenPostId = new PostId(1);
    UpdatePostComposite givenUpdateRequest =
        UpdatePostComposite.builder()
            .id(givenPostId)
            .title(new PostTitle("Updated Post Title"))
            .body(new PostBody("Updated post body content."))
            .storeId(new PostStoreId(2))
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .version(new EntityVersion(1))
            .status(UNPUBLISHED)
            .build();

    Post expectedPost =
        Post.builder()
            .id(givenPostId)
            .title(new PostTitle("Updated Post Title"))
            .body(new PostBody("Updated post body content."))
            .storeId(new PostStoreId(2))
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .status(UNPUBLISHED)
            .readOnly(PostReadOnly.FALSE)
            .build();

    // when
    Response actual = api().body(givenUpdateRequest).post("/ad/posts/update");

    // then
    actual.then().statusCode(OK.value());
    Post actualPost = postRepository.findById(givenPostId);

    assertThat(actualPost)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedPost);
  }

  @Test
  @Sql(scripts = "publish-post.sql")
  void shouldPublishPost_whenPublish_givenPostRequest() {
    // given
    PostId givenPostId = new PostId(1);
    PostIdWithVersionRequest givenRequest =
        PostIdWithVersionRequest.builder().id(new PostId(1)).version(new EntityVersion(1)).build();

    Post expectedPost =
        Post.builder()
            .id(givenPostId)
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .status(PUBLISHED)
            .storeId(new PostStoreId(1))
            .readOnly(PostReadOnly.TRUE)
            .build();

    // when
    Response actual = api().body(givenRequest).post("/ad/posts/publish");

    // then
    actual.then().statusCode(OK.value());
    Post actualPost = postRepository.findById(givenPostId);

    assertThat(actualPost)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedPost);
  }

  @Test
  @Sql(scripts = "unpublish-post.sql")
  void shouldUnpublishPost_whenUnpublish_givenPostRequest() {
    // given
    PostId givenPostId = new PostId(1);
    PostIdWithVersionRequest givenRequest =
        PostIdWithVersionRequest.builder().id(new PostId(1)).version(new EntityVersion(1)).build();

    Post expectedPost =
        Post.builder()
            .id(givenPostId)
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .storeId(new PostStoreId(1))
            .status(UNPUBLISHED)
            .readOnly(PostReadOnly.TRUE)
            .build();

    // when
    Response actual = api().body(givenRequest).post("/ad/posts/unpublish");

    // then
    actual.then().statusCode(OK.value());
    Post actualPost = postRepository.findById(givenPostId);

    assertThat(actualPost)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedPost);
  }

  @Test
  @Sql(scripts = "read-all-posts-by-store.sql")
  void shouldReturnPublishedPostsForStore_whenGetPosts_givenStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostWithImageUrlAppComposite expectedPost = createExpectedTestPost();

    // when
    Response actual = api().param("status", PUBLISHED).get("/ad/posts/{storeId}", givenStoreId);

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(PostWithImageUrlAppComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(List.of(expectedPost));
  }

  @Test
  @Sql("delete-post.sql")
  void shouldDeleteDeliveryOption_whenDelete_givenValidRequest() {
    // given
    PostId givenPostId = new PostId(1);

    PostIdWithVersionRequest givenRequest =
        new PostIdWithVersionRequest(givenPostId, new EntityVersion(1));

    // when
    Response response = api().body(givenRequest).delete("/ad/posts/delete");

    // then
    ResponseAssert.assertThat(response).ok();
    NullPointerException actual =
        catchThrowableOfType(
            NullPointerException.class, () -> postRepository.findById(givenPostId));
    assertThat(actual).isNotNull();
  }

  private static PostWithImageUrlAppComposite createExpectedTestPost() {
    return PostWithImageUrlAppComposite.builder()
        .id(new PostId(1))
        .title(new PostTitle("Test Post Title"))
        .body(new PostBody("Test post body content"))
        .status(PUBLISHED)
        .storeId(new StoreId(1))
        .storeName(new StoreName("fruity"))
        .storeDescription(new StoreDescription("Fruit store description"))
        .readOnly(PostReadOnly.TRUE)
        .version(new EntityVersion(1))
        .build();
  }
}
