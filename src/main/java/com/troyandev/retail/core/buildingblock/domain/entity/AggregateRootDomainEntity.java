package com.troyandev.retail.core.buildingblock.domain.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class AggregateRootDomainEntity extends AuditDomainEntity {

  @Column(name = "update_child")
  private Boolean updateChild;

  protected <C extends AggregateChildDomainEntity<? extends AggregateRootDomainEntity>>
      C enableChildModifications(C childEntity) {
    childEntity.getAuditMetaData().markVersionAsValid();
    updateChild = true;
    return childEntity;
  }

  protected <C extends AggregateChildDomainEntity<? extends AggregateRootDomainEntity>>
      List<C> enableChildModifications(List<C> childEntities) {
    return childEntities.stream().map(this::enableChildModifications).toList();
  }
}
