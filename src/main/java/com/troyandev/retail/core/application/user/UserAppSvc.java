package com.troyandev.retail.core.application.user;

import java.util.List;

import jakarta.validation.ValidationException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.troyandev.retail.core.application.auth.ChangePasswordUserRequest;
import com.troyandev.retail.core.application.auth.SetPasswordUserRequest;
import com.troyandev.retail.core.application.auth.UserPassword;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.composite.SignUpRequest;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;
import com.troyandev.retail.core.domain.model.mail.MailMessage;
import com.troyandev.retail.core.domain.model.security.role.Role;
import com.troyandev.retail.core.domain.model.security.role.RoleRepository;
import com.troyandev.retail.core.domain.model.security.user.User;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFactory;
import com.troyandev.retail.core.domain.model.security.user.UserId;
import com.troyandev.retail.core.domain.model.security.user.UserRepository;
import com.troyandev.retail.core.domain.service.DomainEventPublisher;

@Service
public class UserAppSvc implements ApplicationService {

  private final UserRepository userRepository;

  private final PasswordEncoder passwordEncoder;

  private final AuthenticationManager authenticationManager;

  private final UserFactory userFactory;

  private final RoleRepository roleRepositoryl;

  private final DomainEventPublisher eventPublisher;

  UserAppSvc(
      UserRepository userRepository,
      PasswordEncoder passwordEncoder,
      AuthenticationManager authenticationManager,
      UserFactory userFactory,
      RoleRepository roleRepositoryl,
      DomainEventPublisher eventPublisher) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.userFactory = userFactory;
    this.roleRepositoryl = roleRepositoryl;
    this.eventPublisher = eventPublisher;
  }

  public List<UserAuthorityComposite> getAuthorities(UserId userId) {
    return userRepository.findById(userId).getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .map(UserAuthorityComposite::new)
        .toList();
  }

  public void addRole(UserAddRoleRequest request) {
    User user = userRepository.findById(request.userId(), request.userVersion());
    Role role = roleRepositoryl.findById(request.roleId());
    user.addRole(role);
  }

  public void removeRole(UserRemoveRoleRequest request) {
    User user = userRepository.findById(request.userId(), request.userVersion());
    user.removeRole(request.roleId());
  }

  public User signup(SignUpRequest signUpRequest) {

    checkIfUserEmailIsNotExists(signUpRequest);

    User user = userFactory.create(signUpRequest);

    eventPublisher.publish(
        new MailMessage(
            user.getEmail(),
            "Welcome to Retail",
            "Welcome to Retail, " + user.getFullName().value() + "!"));

    return userRepository.save(user);
  }

  private void checkIfUserEmailIsNotExists(SignUpRequest signUpRequest) {
    if (userRepository.findByEmail(signUpRequest.email()).isPresent()) {
      throw new ValidationException(
          "User with " + signUpRequest.email().value() + " already exists");
    }
  }

  public List<UserInfoProjection> getAllUsersInfo() {
    return userRepository.getUsersInfo();
  }

  public UserInfoProjection getUserInfo(UserEmail userEmail) {
    return userRepository.getUserInfo(userEmail);
  }

  private void checkPassword(UserEmail email, UserPassword password) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(email.value(), password.value()));
  }

  public void changePassword(ChangePasswordUserRequest request, UserEmail userEmail) {

    checkPassword(userEmail, request.currenntPassword());

    UserInfoProjection userInfo = userRepository.getUserInfo(userEmail);

    setPassword(userInfo.id(), request.newPassword(), userInfo.version());
  }

  public void setPassword(SetPasswordUserRequest setPasswordUserRequest) {
    setPassword(
        setPasswordUserRequest.userId(),
        setPasswordUserRequest.newPassword(),
        setPasswordUserRequest.userVersion());
  }

  private void setPassword(UserId userId, UserPassword password, EntityVersion version) {
    User user = userRepository.findById(userId, version);
    user.updatePassword(password.encode(passwordEncoder));
  }

  public void updateUser(UserEmail userEmail, UserUpdateRequest request) {

    UserId userId = userRepository.findUserIdByEmail(userEmail).orElseThrow();
    User user = userRepository.findById(userId, request.version());
    user.update(request.fullName());
  }
}
