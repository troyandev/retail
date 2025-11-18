package com.troyandev.retail.bctx.ad.domain.model.post;

import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.ad.domain.composite.post.PostFullProjection;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class PostRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private PostRepository postRepository;

  @Test
  @Sql("read-post-by-id.sql")
  void shouldReturnPost_whenFindPostDetailsById_givenExistentPostId() {
    // given
    PostId givenPostId = new PostId(1);
    PostFullProjection expectedPost = createExpectedTestPost();

    // when
    PostFullProjection actual = postRepository.findPostDetailsById(givenPostId);
    // MUT not contains:
    // postId = 2 because postId != 1

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedPost);
  }

  @Sql("read-all-posts.sql")
  @Test
  void shouldReturnPublishedPosts_whenListAllPostsByStatus_givenPublishedStatus() {
    // given
    PostFullProjection expectedPost = createExpectedTestPost();

    List<PostFullProjection> expectedPosts = List.of(expectedPost);

    // when
    List<PostFullProjection> actual = postRepository.listByStatus(PUBLISHED);
    // MUT not contains:
    // postId = 2 because status != PUBLISHED

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedPosts);
  }

  @Sql("read-all-posts.sql")
  @Test
  void shouldReturnAllPosts_whenListAllPostsByStatus_givenNoStatus() {
    // given
    PostFullProjection expectedPublishedPost =
        PostFullProjection.builder()
            .id(new PostId(1))
            .title(new PostTitle("Test Post Title"))
            .body(new PostBody("Test post body content"))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .status(PUBLISHED)
            .storeId(new PostStoreId(1))
            .readOnly(PostReadOnly.TRUE)
            .version(new EntityVersion(1))
            .build();

    PostFullProjection expectedDraftPost =
        PostFullProjection.builder()
            .id(new PostId(2))
            .title(new PostTitle("Draft Post Title"))
            .body(new PostBody("Draft post body content"))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88432"))
            .status(UNPUBLISHED)
            .storeId(new PostStoreId(1))
            .readOnly(PostReadOnly.FALSE)
            .version(new EntityVersion(1))
            .build();

    List<PostFullProjection> expectedPosts = List.of(expectedPublishedPost, expectedDraftPost);

    // when
    List<PostFullProjection> actual = postRepository.list();

    // then
    assertThat(actual).isEqualTo(expectedPosts);
  }

  @Sql("read-all-posts-by-store.sql")
  @Test
  void
      shouldReturnPublishedPostsForStore_whenListByStoreAndStatus_givenPublishedStatusAndStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostFullProjection expectedPost = createExpectedTestPost();

    List<PostFullProjection> expectedPosts = List.of(expectedPost);

    // when
    List<PostFullProjection> actual = postRepository.listByStoreAndStatus(givenStoreId, PUBLISHED);
    // MUT not contains:
    // postId = 2 because status != PUBLISHED
    // postId = 3 because storeId != 1
    // postId = 4 because storeId != 1 && status != PUBLISHED

    // then
    assertThat(actual).isEqualTo(expectedPosts);
  }

  @Sql("read-all-posts-by-store.sql")
  @Test
  void shouldReturnPostsForStore_whenListByStore_givenPublishedStatusAndStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostFullProjection expectedPost = createExpectedTestPost();

    PostFullProjection expectedDraftPost =
        PostFullProjection.builder()
            .id(new PostId(2))
            .title(new PostTitle("Draft Post Title"))
            .body(new PostBody("Draft post body content"))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88432"))
            .status(UNPUBLISHED)
            .storeId(new PostStoreId(1))
            .readOnly(PostReadOnly.FALSE)
            .version(new EntityVersion(1))
            .build();

    List<PostFullProjection> expectedPosts = List.of(expectedPost, expectedDraftPost);

    // when
    List<PostFullProjection> actual = postRepository.listByStore(givenStoreId);
    // MUT not contains:
    // postId = 3 because storeId != 1
    // postId = 4 because storeId != 1 && status != PUBLISHED

    // then
    assertThat(actual).isEqualTo(expectedPosts);
  }

  @Sql("read-all-posts-by-store.sql")
  @Test
  void
      shouldReturnPublishedPostsForStore_whenListAllPostsByStatus_givenPublishedStatusAndStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostFullProjection expectedPost = createExpectedTestPost();

    List<PostFullProjection> expectedPosts = List.of(expectedPost);

    // when
    List<PostFullProjection> actual = postRepository.listByStoreAndStatus(givenStoreId, PUBLISHED);
    // MUT not contains:
    // postId = 2 because status != PUBLISHED
    // postId = 3 because storeId != 1
    // postId = 4 because storeId != 1 && status != PUBLISHED

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedPosts);
  }

  @Sql("read-all-posts.sql")
  @Test
  void shouldReturnPublishedPosts_whenListPublishedPosts_givenNothing() {
    // given
    PostFullProjection expectedPost = createExpectedTestPost();

    List<PostFullProjection> expectedPosts = List.of(expectedPost);

    // when
    List<PostFullProjection> actual = postRepository.listPublished();
    // MUT not contains:
    // postId = 2 because status != PUBLISHED

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedPosts);
  }

  private static PostFullProjection createExpectedTestPost() {
    return PostFullProjection.builder()
        .id(new PostId(1))
        .title(new PostTitle("Test Post Title"))
        .body(new PostBody("Test post body content"))
        .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
        .status(PUBLISHED)
        .storeId(new PostStoreId(1))
        .version(new EntityVersion(1))
        .readOnly(PostReadOnly.TRUE)
        .build();
  }

  @Sql("read-all-posts-by-store.sql")
  @Test
  void shouldReturnPublishedPostsForStore_whenListPublishedPostsByStatus_givenStoreId() {
    // given
    PostStoreId givenStoreId = new PostStoreId(1);
    PostFullProjection expectedPost = createExpectedTestPost();

    List<PostFullProjection> expectedPosts = List.of(expectedPost);

    // when
    List<PostFullProjection> actual = postRepository.listPublishedByStore(givenStoreId);
    // MUT not contains:
    // postId = 2 because status != PUBLISHED
    // postId = 3 because storeId != 1
    // postId = 4 because storeId != 1 && status != PUBLISHED

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedPosts);
  }
}
