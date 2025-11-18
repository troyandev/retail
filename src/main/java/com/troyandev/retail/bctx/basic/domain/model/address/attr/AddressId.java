package com.troyandev.retail.bctx.basic.domain.model.address.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record AddressId(
    @SequenceGenerator(
            name = "address_id_seq",
            sequenceName = "address_id_seq",
            schema = "basic",
            allocationSize = 1)
        @GeneratedValue(generator = "address_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
