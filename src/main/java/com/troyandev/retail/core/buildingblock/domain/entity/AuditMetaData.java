package com.troyandev.retail.core.buildingblock.domain.entity;

import java.time.LocalDateTime;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Transient;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import com.troyandev.retail.core.buildingblock.domain.value.DomainValue;

/** Should be record, but so far not works for Audit. */
@Embeddable
public final class AuditMetaData implements DomainValue {

  private static final long serialVersionUID = 1L;

  @CreatedDate
  @Column(nullable = false, updatable = false, name = "created_at")
  private LocalDateTime createdAt;

  @LastModifiedDate
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @CreatedBy
  @AttributeOverride(
      column = @Column(nullable = false, updatable = false, name = "created_by"),
      name = "value")
  private AuditUser createdBy;

  @LastModifiedBy
  @AttributeOverride(column = @Column(name = "updated_by"), name = "value")
  private AuditUser updatedBy;

  @Transient private boolean validVersion = true;

  void markVersionAsValid() {
    validVersion = true;
  }

  void markVersionAsInvalid() {
    validVersion = false;
  }

  boolean hasValidVersion() {
    return validVersion;
  }
}
