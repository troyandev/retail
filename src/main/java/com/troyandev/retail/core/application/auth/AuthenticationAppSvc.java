package com.troyandev.retail.core.application.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.domain.composite.JwtComposite;
import com.troyandev.retail.core.domain.model.security.user.User;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserRepository;
import com.troyandev.retail.core.domain.service.JwtService;

@Service
public class AuthenticationAppSvc implements ApplicationService {

  private final UserRepository userRepository;

  private final AuthenticationManager authenticationManager;

  private final JwtService jwtService;

  AuthenticationAppSvc(
      UserRepository userRepository,
      AuthenticationManager authenticationManager,
      JwtService jwtService) {
    this.userRepository = userRepository;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
  }

  public JwtComposite authenticate(LoginUserRequest request) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.email().value(), request.password().value()));
    return getJsonWebToken(request.email());
  }

  public JwtComposite refreshToken(UserEmail userEmail) {
    return getJsonWebToken(userEmail);
  }

  private JwtComposite getJsonWebToken(UserEmail userEmail) {
    User user = userRepository.findByEmail(userEmail).orElseThrow();
    return jwtService.generateToken(user);
  }
}
