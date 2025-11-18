package com.troyandev.retail.bctx.ad.domain.model.post.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record PostReadOnly(@JsonValue @Column(name = "read_only") Boolean value)
    implements DomainAttribute {

  public static final PostReadOnly TRUE = new PostReadOnly(true);
  public static final PostReadOnly FALSE = new PostReadOnly(false);

}
