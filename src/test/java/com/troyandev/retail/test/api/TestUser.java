package com.troyandev.retail.test.api;

import com.troyandev.retail.core.application.auth.UserPassword;
import com.troyandev.retail.core.domain.composite.SignUpRequest;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

public record TestUser(UserEmail email, UserPassword password, UserFullName fullName) {

  public static final TestUser DEFAULT_USER = new TestUser("test@mail.com");

  public TestUser(String userEmail) {
    this(new UserEmail(userEmail), new UserPassword("1234"),
            new UserFullName(userEmail));
  }

  public SignUpRequest toSignUpRequest() {
    return new SignUpRequest(email, password, fullName);
  }
}