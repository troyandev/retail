package com.troyandev.retail.core.domain.model.image;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ImageKey(
    @JsonValue @Size(min = 36, max = 36) @Column(name = "image_key") String value)
    implements DomainAttribute {

  public ImageKey() {
    this(UUID.randomUUID().toString());
  }
}
