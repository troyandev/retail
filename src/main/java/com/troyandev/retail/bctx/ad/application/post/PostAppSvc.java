package com.troyandev.retail.bctx.ad.application.post;

import java.util.List;
import java.util.Optional;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.application.ext.StoreExtSvc;
import com.troyandev.retail.bctx.ad.domain.composite.post.CreatePostComposite;
import com.troyandev.retail.bctx.ad.domain.composite.post.PostFullProjection;
import com.troyandev.retail.bctx.ad.domain.composite.post.UpdatePostComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.Post;
import com.troyandev.retail.bctx.ad.domain.model.post.PostFactory;
import com.troyandev.retail.bctx.ad.domain.model.post.PostRepository;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class PostAppSvc implements ApplicationService {

  private final PostRepository postRepository;

  private final ImageExtSvc imageService;

  private final PostMapper postMapper;

  private final PostFactory postFactory;

  private final StoreExtSvc storeExtSvc;

  PostAppSvc(
      PostRepository postRepository,
      ImageExtSvc imageService,
      PostMapper postMapper,
      PostFactory postFactory,
      StoreExtSvc storeExtSvc) {
    this.imageService = imageService;
    this.postRepository = postRepository;
    this.postMapper = postMapper;
    this.postFactory = postFactory;
    this.storeExtSvc = storeExtSvc;
  }

  public List<PostWithImageUrlAppComposite> getAllPosts() {
    List<PostFullProjection> posts = postRepository.list();
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public List<PostWithImageUrlAppComposite> getPostsByStatus(PostStatus status) {
    List<PostFullProjection> posts = postRepository.listByStatus(status);
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public List<PostWithImageUrlAppComposite> getPostsByStoreAndStatus(
      PostStoreId storeId, PostStatus status) {
    List<PostFullProjection> posts = postRepository.listByStoreAndStatus(storeId, status);
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public List<PostWithImageUrlAppComposite> getPostsByStore(PostStoreId storeId) {
    List<PostFullProjection> posts = postRepository.listByStore(storeId);
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public List<PostWithImageUrlAppComposite> getPublishedPosts() {
    List<PostFullProjection> posts = postRepository.listPublished();
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public List<PostWithImageUrlAppComposite> getPublishedPostsByStore(PostStoreId storeId) {
    List<PostFullProjection> posts = postRepository.listPublishedByStore(storeId);
    return posts.stream().map(this::mapToPostWithImageUrlAndStore).toList();
  }

  public PostId updatePost(UpdatePostComposite request) {
    checkIfStoreExists(request.storeId());
    Post post = postRepository.findById(request.id(), request.version());
    post.updateFields(request);
    return post.getId();
  }

  public PostId publishPost(PostIdWithVersionRequest request) {
    Post post = postRepository.findById(request.id(), request.version());
    post.publish();
    return post.getId();
  }

  public PostId unpublishPost(PostIdWithVersionRequest request) {
    Post post = postRepository.findById(request.id(), request.version());
    post.unpublish();
    return post.getId();
  }

  public PostId createPost(CreatePostComposite request) {
    checkIfStoreExists(request.storeId());
    Post post = postFactory.create(request);
    postRepository.save(post);
    return post.getId();
  }

  private void checkIfStoreExists(PostStoreId storeId) {
    if (!storeExtSvc.isStoreExist(storeId)) {
      throw new ValidationException("Store with " + storeId + " not exists");
    }
  }

  public PostWithImageUrlAppComposite getPostDetails(PostId postId) {
    PostFullProjection post = postRepository.findPostDetailsById(postId);
    return mapToPostWithImageUrlAndStore(post);
  }

  public void delete(PostIdWithVersionRequest request) {
    Post post = postRepository.findById(request.id(), request.version());
    postRepository.delete(post);
  }

  private PostWithImageUrlAppComposite mapToPostWithImageUrlAndStore(PostFullProjection post) {
    Optional<ImageUrl> imageUrl = imageService.getImageUrl(post.imageKey());
    StoreProjection store = storeExtSvc.findById(post.storeId());
    return postMapper.toPostWithImageUrlAppComposite(post, imageUrl.orElse(null), store);
  }
}
