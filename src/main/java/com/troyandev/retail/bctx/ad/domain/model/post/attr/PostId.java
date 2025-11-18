package com.troyandev.retail.bctx.ad.domain.model.post.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record PostId(
    @SequenceGenerator(
            name = "post_id_seq",
            sequenceName = "post_id_seq",
            schema = "ad",
            allocationSize = 1)
        @GeneratedValue(generator = "post_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
