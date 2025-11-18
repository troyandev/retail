package com.troyandev.retail.core.buildingblock.domain.entity;

import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record AuditUser(@JsonValue String value) implements DomainAttribute {

}
