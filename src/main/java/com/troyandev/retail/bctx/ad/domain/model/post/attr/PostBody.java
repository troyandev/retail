package com.troyandev.retail.bctx.ad.domain.model.post.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record PostBody(@JsonValue @Column(name = "body") String value) implements DomainAttribute {

}
