package com.troyandev.retail.bctx.ad.adapter.post;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.application.post.PostAppSvc;
import com.troyandev.retail.bctx.ad.application.post.PostIdWithVersionRequest;
import com.troyandev.retail.bctx.ad.domain.composite.post.CreatePostComposite;
import com.troyandev.retail.bctx.ad.domain.composite.post.UpdatePostComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/ad/posts")
public class PostController implements ApiController {

  private final PostAppSvc postService;

  PostController(PostAppSvc postService) {
    this.postService = postService;
  }

  @PostMapping
  @Transactional
  public PostId addPost(@RequestBody @Valid CreatePostComposite request) {
    return postService.createPost(request);
  }

  @PostMapping("/update")
  @Transactional
  public PostId updatePost(@RequestBody @Valid UpdatePostComposite request) {
    return postService.updatePost(request);
  }

  @PostMapping("/publish")
  @Transactional
  public PostId publishPost(@RequestBody @Valid PostIdWithVersionRequest request) {
    return postService.publishPost(request);
  }

  @PostMapping("/unpublish")
  @Transactional
  public PostId unpublishPost(@RequestBody @Valid PostIdWithVersionRequest request) {
    return postService.unpublishPost(request);
  }

  @GetMapping
  public List<PostWithImageUrlAppComposite> getPosts(
      @RequestParam(required = false) @Valid @Nullable PostStatus status) {

    if (status != null) {
      return postService.getPostsByStatus(status);
    } else {
      return postService.getAllPosts();
    }
  }

  @GetMapping("/{storeId}")
  public List<PostWithImageUrlAppComposite> getPostsByStore(
      @PathVariable @Valid @NotNull PostStoreId storeId,
      @RequestParam(required = false) @Valid @Nullable PostStatus status) {

    if (status != null) {
      return postService.getPostsByStoreAndStatus(storeId, status);
    } else {
      return postService.getPostsByStore(storeId);
    }
  }

  @DeleteMapping("/delete")
  @Transactional
  public void deletePost(@RequestBody @Valid PostIdWithVersionRequest request) {
    postService.delete(request);
  }
}
