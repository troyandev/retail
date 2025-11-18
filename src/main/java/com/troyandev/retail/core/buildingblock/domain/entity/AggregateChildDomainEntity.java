package com.troyandev.retail.core.buildingblock.domain.entity;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class AggregateChildDomainEntity<P extends AggregateRootDomainEntity>
    extends AuditDomainEntity {

  protected abstract P getParent();
}
