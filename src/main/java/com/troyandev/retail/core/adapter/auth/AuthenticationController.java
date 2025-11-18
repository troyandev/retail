package com.troyandev.retail.core.adapter.auth;

import java.security.Principal;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.core.application.auth.AuthenticationAppSvc;
import com.troyandev.retail.core.application.auth.ChangePasswordUserRequest;
import com.troyandev.retail.core.application.auth.LoginUserRequest;
import com.troyandev.retail.core.application.user.UserAppSvc;
import com.troyandev.retail.core.application.user.UserUpdateRequest;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;
import com.troyandev.retail.core.domain.composite.JwtComposite;
import com.troyandev.retail.core.domain.composite.SignUpRequest;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;
import com.troyandev.retail.core.domain.model.security.user.User;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

@RequestMapping("/auth")
@RestController
public class AuthenticationController implements ApiController {

  private final AuthenticationAppSvc authenticationService;

  private final UserAppSvc userService;

  public AuthenticationController(
      AuthenticationAppSvc authenticationService, UserAppSvc userService) {
    this.authenticationService = authenticationService;
    this.userService = userService;
  }

  @PostMapping("/signup")
  @Transactional
  public UserEmail register(@RequestBody @Valid SignUpRequest signUpRequest) {
    User registeredUser = userService.signup(signUpRequest);
    return registeredUser.getEmail();
  }

  @GetMapping("/user-details")
  public UserInfoProjection getUserDetails(Principal principal) {
    return userService.getUserInfo(new UserEmail(principal.getName()));
  }

  @GetMapping("/refresh-token")
  public JwtComposite getToken(Principal principal) {
    return authenticationService.refreshToken(new UserEmail(principal.getName()));
  }

  @PostMapping("/login")
  @Transactional
  public JwtComposite authenticate(@RequestBody @Valid LoginUserRequest loginUserRequest) {

    return authenticationService.authenticate(loginUserRequest);
  }

  @PostMapping("/change-password")
  @Transactional
  public String changePassword(
      @RequestBody @Valid ChangePasswordUserRequest changePasswordUserRequest,
      Principal principal) {

    userService.changePassword(changePasswordUserRequest, new UserEmail(principal.getName()));

    return "Password has been changed succesfully";
  }

  @PostMapping("/user/update")
  @Transactional
  public void updateUser(@RequestBody @Valid UserUpdateRequest request, Principal principal) {

    userService.updateUser(new UserEmail(principal.getName()), request);
  }
}
