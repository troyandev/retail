package com.troyandev.retail.bctx.ad.adapter;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

import com.troyandev.retail.bctx.ad.application.composite.PostWithImageUrlAppComposite;
import com.troyandev.retail.bctx.ad.application.post.PostAppSvc;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/ad/public")
public class PublicAdController implements ApiController {

  private final PostAppSvc postService;

  PublicAdController(PostAppSvc postService) {
    this.postService = postService;
  }

  @GetMapping("/posts")
  @Operation(summary = "public")
  public List<PostWithImageUrlAppComposite> getPublishedPosts(
      @RequestParam(value = "store_id", required = false) @Valid @Nullable PostStoreId storeId) {
    if (storeId != null) {
      return postService.getPublishedPostsByStore(storeId);
    } else {
      return postService.getPublishedPosts();
    }
  }

  @GetMapping("/posts/{id}")
  @Operation(summary = "public")
  public PostWithImageUrlAppComposite getPostDetails(@PathVariable @Valid PostId id) {
    return postService.getPostDetails(id);
  }
}
