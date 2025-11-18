package com.troyandev.retail.core.domain.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.troyandev.retail.core.domain.model.security.role.Role;
import com.troyandev.retail.core.domain.model.security.role.RoleName;
import com.troyandev.retail.core.domain.model.security.role.RoleRepository;
import com.troyandev.retail.core.domain.model.security.user.User;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserRepository;

@Service
public class CurrentUserService {

  private final UserRepository userRepository;

  private final RoleRepository roleRepository;

  CurrentUserService(UserRepository userRepository, RoleRepository roleRepository) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
  }

  /** check if current user has role name. */
  public boolean hasRole(RoleName role) {
    return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .anyMatch(authority -> authority.equals(role.name()));
  }

  public boolean isAdmin() {
    return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .anyMatch(authority -> authority.equals(RoleName.ROLE_ADMIN.name()));
  }

  public void assignCustomerRoleToUser(UserEmail userEmail) {
    Role role = roleRepository.find(RoleName.ROLE_CUSTOMER);
    User user = userRepository.findByEmail(userEmail).orElseThrow();
    user =
        userRepository.findById(
            user.getId(), user.getVersion()); // TODO Fix incorrect optimistic locking
    user.addRole(role);
  }
}
