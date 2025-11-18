package com.troyandev.retail.core.domain.model.security.user;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.troyandev.retail.core.application.auth.UserPassword;
import com.troyandev.retail.core.domain.composite.SignUpRequest;

@ExtendWith(MockitoExtension.class)
class UserFactoryUnitTest {

  @Mock
  private PasswordEncoder passwordEncoder;

  @InjectMocks
  private UserFactory userFactory;

  @Test
  void shouldCreateUserWithLowerCaseEmail_whenCreate_givenSignUpRequestWithUpperCaseEmail() {
    
    // given
    
    when(passwordEncoder.encode(any())).thenReturn("encodedPassword");
    
    SignUpRequest signUpRequest = SignUpRequest.builder()
        .email(new UserEmail("UpperCase@mail.com"))
        .fullName(new UserFullName("John Doe"))
        .password(new UserPassword("password"))
        .build();
    
    User expectedUser = User.builder()
        .fullName(new UserFullName("John Doe"))
        .email(new UserEmail("uppercase@mail.com"))
        .password(new UserPasswordEncoded("encodedPassword")).build();
    
    // when
    User actualUser = userFactory.create(signUpRequest);
    
    // then
    assertThat(actualUser).usingRecursiveComparison().isEqualTo(expectedUser);
  }

}
