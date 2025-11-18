package com.troyandev.retail.core.application.role;

import java.util.List;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.domain.model.composite.RoleProjection;
import com.troyandev.retail.core.domain.model.security.privilege.Privilege;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeRepository;
import com.troyandev.retail.core.domain.model.security.role.Role;
import com.troyandev.retail.core.domain.model.security.role.RoleFactory;
import com.troyandev.retail.core.domain.model.security.role.RoleRepository;

@Service
public class RoleAppSvc implements ApplicationService {

  private final RoleRepository roleRepository;
  private final RoleFactory roleFactory;
  private final PrivilegeRepository privilegeRepository;

  RoleAppSvc(
      RoleRepository roleRepository,
      RoleFactory roleFactory,
      PrivilegeRepository privilegeRepository) {
    this.roleRepository = roleRepository;
    this.roleFactory = roleFactory;
    this.privilegeRepository = privilegeRepository;
  }

  public List<RoleProjection> getAll() {
    return roleRepository.getAll();
  }

  public void addPrivilege(RoleAddPrivilageRequest request) {
    Privilege privilege = privilegeRepository.findById(request.privilegeId());
    Role role = roleRepository.findById(request.roleId(), request.roleVersion());
    role.addPrivilege(privilege);
  }

  public boolean removePrivilege(RoleRemovePrivilegeRequest request) {
    Role role = roleRepository.findById(request.roleId(), request.roleVersion());
    return role.removePrivilege(request.privilegeId());
  }

  public void createRole(RoleCreateRequest request) {
    if (roleRepository.exists(request.name())) {
      throw new ValidationException("Role with name: " + request.name() + " already exists");
    }
    Role role = roleFactory.create(request.name(), request.description());
    roleRepository.save(role);
  }
}
