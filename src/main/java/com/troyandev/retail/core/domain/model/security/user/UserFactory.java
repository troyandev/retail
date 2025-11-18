package com.troyandev.retail.core.domain.model.security.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;
import com.troyandev.retail.core.domain.composite.SignUpRequest;

@Component
public class UserFactory implements DomainFactory {

  private final PasswordEncoder passwordEncoder;

  UserFactory(PasswordEncoder passwordEncoder) {
    this.passwordEncoder = passwordEncoder;
  }

  public User create(SignUpRequest signUpRequest) {

    UserEmail lowerCaseUserEmail = userEmailToLowerCase(signUpRequest);

    return new User(
        signUpRequest.fullName(),
        lowerCaseUserEmail,
        signUpRequest.password().encode(passwordEncoder));
  }

  /** user email should always be in lower case. */
  private UserEmail userEmailToLowerCase(SignUpRequest signUpRequest) {
    return new UserEmail(signUpRequest.email().value().toLowerCase());
  }
}
