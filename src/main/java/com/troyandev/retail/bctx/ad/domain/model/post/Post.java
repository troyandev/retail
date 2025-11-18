package com.troyandev.retail.bctx.ad.domain.model.post;

import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.PUBLISHED;
import static com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus.UNPUBLISHED;
import static jakarta.persistence.EnumType.STRING;
import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.ValidationException;

import com.troyandev.retail.bctx.ad.domain.composite.post.UpdatePostComposite;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostBody;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostReadOnly;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStatus;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostTitle;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Entity
@Table(name = "post", schema = "ad")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Post extends AuditDomainEntity {

  @EmbeddedId private PostId id;

  private PostTitle title;

  @Nullable private PostBody body;

  @Nullable private ImageKey imageKey;

  @Enumerated(STRING)
  @Column(name = "status")
  private PostStatus status;

  private PostReadOnly readOnly;

  private PostStoreId storeId;

  Post(
      PostTitle title,
      PostBody body,
      ImageKey imageKey,
      PostStatus status,
      PostReadOnly readOnly,
      PostStoreId storeId) {
    this.title = requireNonNull(title);
    this.body = body;
    this.imageKey = imageKey;
    this.status = requireNonNull(status);
    this.readOnly = requireNonNull(readOnly);
    this.storeId = requireNonNull(storeId);
  }

  public boolean isReadOnly() {
    return PostReadOnly.TRUE.equals(readOnly);
  }

  public void setReadOnly() {
    this.readOnly = PostReadOnly.TRUE;
  }

  public void updateFields(UpdatePostComposite request) {

    validate();

    this.title = request.title();
    this.body = request.body();
    this.imageKey = request.imageKey();
    this.storeId = request.storeId();
    this.status = request.status();
  }

  public void publish() {
    this.status = PUBLISHED;
    setReadOnly();
  }

  public void unpublish() {
    this.status = UNPUBLISHED;
  }

  /**
   * This method validates.
   *
   * <ul>
   *   <li>If the post is in the {@code PUBLISHED} state, a {@link ValidationException} is thrown
   *       because updates to published posts are not allowed.
   *   <li>If the post is marked as read-only, a {@link ValidationException} is thrown because
   *       read-only posts cannot be modified.
   * </ul>
   */
  private void validate() {
    if (PUBLISHED == this.status) {
      throw new ValidationException("Post can't be updated in published state");
    }

    if (isReadOnly()) {
      throw new ValidationException("Post can't be updated as it is read-only");
    }
  }
}
