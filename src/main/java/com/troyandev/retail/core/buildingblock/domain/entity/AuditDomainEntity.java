package com.troyandev.retail.core.buildingblock.domain.entity;

import lombok.Getter;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Version;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditDomainEntity implements DomainEntity {

  @Version
  @Column(name = "version")
  private Integer version;

  private AuditMetaData auditMetaData = new AuditMetaData();

  public final EntityVersion getVersion() {
    return new EntityVersion(version);
  }

  @PostLoad
  public final void markVersionAsInvalid() {
    auditMetaData.markVersionAsInvalid();
  }

  @PreUpdate
  public final void optimistingLockCheck() {

    if (!auditMetaData.hasValidVersion()) {

      if (this instanceof AggregateChildDomainEntity<?> child) {
        throw new OptimisticLockException(
            "Can't save "
                + this.getClass().getCanonicalName()
                + " as it is AggregateChildDomainEntity and modification"
                + " was not enabled by its parent "
                + child.getParent().getClass().getCanonicalName()
                + ".enableChildModifications");
      }

      throw new OptimisticLockException(
          "Can't save "
              + this.getClass().getCanonicalName()
              + " as it was loaded without version validation");
    }
  }
}
