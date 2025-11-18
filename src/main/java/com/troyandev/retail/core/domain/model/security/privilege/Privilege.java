package com.troyandev.retail.core.domain.model.security.privilege;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import org.springframework.security.core.GrantedAuthority;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Table(name = "privilege", schema = "core")
@Entity
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Privilege extends AuditDomainEntity implements GrantedAuthority {

  private static final long serialVersionUID = 1L;

  @EmbeddedId private PrivilegeId id;

  private PrivilegeName name;

  private PrivilegeDescription description;

  Privilege(PrivilegeName name, PrivilegeDescription description) {
    this.name = requireNonNull(name);
    this.description = requireNonNull(description);
  }

  @Override
  public String getAuthority() {
    return name.value();
  }
}
