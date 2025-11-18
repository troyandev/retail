package com.troyandev.retail.core.adapter.admin;

import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.core.application.auth.SetPasswordUserRequest;
import com.troyandev.retail.core.application.privilege.PrivilegeAppSvc;
import com.troyandev.retail.core.application.privilege.PrivilegeCreateRequest;
import com.troyandev.retail.core.application.role.RoleAddPrivilageRequest;
import com.troyandev.retail.core.application.role.RoleAppSvc;
import com.troyandev.retail.core.application.role.RoleCreateRequest;
import com.troyandev.retail.core.application.role.RoleRemovePrivilegeRequest;
import com.troyandev.retail.core.application.user.UserAddRoleRequest;
import com.troyandev.retail.core.application.user.UserAppSvc;
import com.troyandev.retail.core.application.user.UserAuthorityComposite;
import com.troyandev.retail.core.application.user.UserRemoveRoleRequest;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;
import com.troyandev.retail.core.domain.model.composite.PrivilegeProjection;
import com.troyandev.retail.core.domain.model.composite.RoleProjection;
import com.troyandev.retail.core.domain.model.security.user.UserId;

@RestController
@RequestMapping("/api/admin")
public class AdminController implements ApiController {

  private final UserAppSvc userAppSvc;
  private final PrivilegeAppSvc privilegeAppSvc;
  private final RoleAppSvc roleAppSvc;

  AdminController(UserAppSvc userAppSvc, PrivilegeAppSvc privilegeAppSvc, RoleAppSvc roleAppSvc) {
    this.userAppSvc = userAppSvc;
    this.privilegeAppSvc = privilegeAppSvc;
    this.roleAppSvc = roleAppSvc;
  }

  @Transactional
  @PostMapping("/set-password")
  public void setPassword(
      @RequestBody @Valid @NotNull SetPasswordUserRequest setPasswordUserRequest) {
    userAppSvc.setPassword(setPasswordUserRequest);
  }

  @GetMapping("/user")
  public List<UserInfoProjection> getAllUsers() {
    return userAppSvc.getAllUsersInfo();
  }

  @Transactional
  @PostMapping("/user/role/add")
  public void addRole(@Valid @NotNull @RequestBody UserAddRoleRequest request) {
    userAppSvc.addRole(request);
  }

  @Transactional
  @PostMapping("/user/role/remove")
  public void removeRole(@Valid @NotNull @RequestBody UserRemoveRoleRequest request) {
    userAppSvc.removeRole(request);
  }

  @GetMapping("/user/auth")
  public List<UserAuthorityComposite> getUserAuthorities(
      @Valid @NotNull @RequestParam("user_id") UserId userId) {
    return userAppSvc.getAuthorities(userId);
  }

  @GetMapping("/privilege")
  public List<PrivilegeProjection> getPrivileges() {
    return privilegeAppSvc.getAllPrivileges();
  }

  @Transactional
  @PostMapping("/privilege")
  public void createPrivilege(@Valid @NotNull @RequestBody PrivilegeCreateRequest request) {
    privilegeAppSvc.create(request);
  }

  @GetMapping("/role")
  public List<RoleProjection> getRoles() {
    return roleAppSvc.getAll();
  }

  @Transactional
  @PostMapping("/role")
  public void createRole(@Valid @NotNull @RequestBody RoleCreateRequest request) {
    roleAppSvc.createRole(request);
  }

  @Transactional
  @PostMapping("/role/add")
  public void addPrivilageToRole(@Valid @NotNull @RequestBody RoleAddPrivilageRequest request) {
    roleAppSvc.addPrivilege(request);
  }

  @Transactional
  @PostMapping("/role/remove")
  public void removePrivilageFromRole(
      @Valid @NotNull @RequestBody RoleRemovePrivilegeRequest request) {
    roleAppSvc.removePrivilege(request);
  }
}
