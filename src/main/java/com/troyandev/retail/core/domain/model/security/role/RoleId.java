package com.troyandev.retail.core.domain.model.security.role;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainEntityId;

@Embeddable
public record RoleId(
    @SequenceGenerator(
            name = "role_id_seq",
            sequenceName = "role_id_seq",
            schema = "core",
            allocationSize = 1)
        @GeneratedValue(generator = "role_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainEntityId {

}
