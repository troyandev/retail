package com.troyandev.retail.core.domain.model.security.user;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.troyandev.retail.core.domain.model.security.user.User.UserBuilder;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class UserRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private UserRepository userRepository;

  @Test
  void shouldSaveUser_whenSaveUser_givenUser() {
    // given

    UserBuilder userBuilder =
        User.builder()
            .fullName(new UserFullName("email"))
            .email(new UserEmail("email"))
            .password(new UserPasswordEncoded("pass"));

    User givenUser = userBuilder.build();

    User expectedUser = userBuilder.build();

    // when
    User actual = userRepository.save(givenUser);
    // then

    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("id", "version", "auditMetaData")
        .isEqualTo(expectedUser);
  }
}
