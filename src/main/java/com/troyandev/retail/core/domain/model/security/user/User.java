package com.troyandev.retail.core.domain.model.security.user;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.FetchType.EAGER;
import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.security.role.Role;
import com.troyandev.retail.core.domain.model.security.role.RoleId;

@Table(name = "user", schema = "core")
@Entity
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public final class User extends AuditDomainEntity implements UserDetails {

  private static final long serialVersionUID = 1L;

  @EmbeddedId private UserId id;

  private UserFullName fullName;

  private UserEmail email;

  private UserPasswordEncoded password;

  @ManyToMany(fetch = EAGER, cascade = MERGE)
  @JoinTable(
      name = "user_role",
      schema = "core",
      joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
      inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"))
  private Set<Role> roles;

  User(UserFullName fullName, UserEmail email, UserPasswordEncoded password) {
    this.fullName = requireNonNull(fullName);
    this.email = requireNonNull(email);
    this.password = requireNonNull(password);
  }

  public void addRole(Role role) {
    if (roles == null) {
      roles = new HashSet<>();
    }
    roles.add(role);
  }

  public boolean removeRole(RoleId roleId) {
    if (roles == null) {
      return false;
    }
    return roles.removeIf(r -> r.getId().equals(roleId));
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return roles.stream().map(Role::getAuthorities).flatMap(Collection::stream).toList();
  }

  @Override
  public String getUsername() {
    return email.value();
  }

  @Override
  public String getPassword() {
    return password.value();
  }

  /** Used for Audit entity createBy, modifiedBy columns. */
  @Override
  public String toString() {
    return email.value();
  }

  public void updatePassword(UserPasswordEncoded password) {
    this.password = password;
  }

  public void update(UserFullName fullName) {
    this.fullName = requireNonNull(fullName);
  }
}
