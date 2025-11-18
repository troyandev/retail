package com.troyandev.retail.core.domain.model.security.role;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.FetchType.EAGER;
import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.security.privilege.Privilege;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeId;

@Table(name = "role", schema = "core")
@Entity
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Role extends AuditDomainEntity implements Serializable {

  private static final long serialVersionUID = 1L;

  @EmbeddedId private RoleId id;

  @Enumerated(STRING)
  @Column(name = "name")
  private RoleName name;

  private RoleDescription description;

  @ManyToMany(fetch = EAGER)
  @JoinTable(
      name = "role_privilege",
      schema = "core",
      joinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"),
      inverseJoinColumns = @JoinColumn(name = "privilege_id", referencedColumnName = "id"))
  private Set<Privilege> privileges;

  Role(RoleName name, RoleDescription description, Set<Privilege> privileges) {
    this.name = requireNonNull(name);
    this.description = requireNonNull(description);
    this.privileges = requireNonNull(privileges);
  }

  public void addPrivilege(Privilege privilege) {
    if (privileges == null) {
      privileges = new HashSet<>();
    }
    privileges.add(privilege);
  }

  public boolean removePrivilege(PrivilegeId privilegeId) {

    if (privileges == null) {
      return false;
    }

    return privileges.removeIf(p -> p.getId().equals(privilegeId));
  }

  public Collection<GrantedAuthority> getAuthorities() {
    Set<GrantedAuthority> authorities = new HashSet<>();
    authorities.add(new SimpleGrantedAuthority(name.name()));
    authorities.addAll(privileges);
    return authorities;
  }
}
