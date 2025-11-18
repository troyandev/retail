package com.troyandev.retail.core.domain.model.security.user;

import static com.troyandev.retail.core.domain.model.security.user.QUser.user;
import static java.util.Optional.ofNullable;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;
import com.troyandev.retail.core.domain.composite.QUserInfoProjection;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;

@Repository
public class UserRepository extends AbstractDomainRepository<User, UserId> {

  UserRepository() {
    super(user, user.id);
  }

  public Optional<UserId> findUserIdByEmail(UserEmail email) {
    return ofNullable(
        select(user.id).where(user.email.value.equalsIgnoreCase(email.value())).fetchOne());
  }

  public Optional<User> findByEmail(UserEmail email) {
    return ofNullable(
        from(user).where(user.email.value.equalsIgnoreCase(email.value())).fetchOne());
  }

  public UserInfoProjection getUserInfo(UserEmail userEmail) {
    return checkExistent(
        select(
                new QUserInfoProjection(
                    user.id, user.email, user.fullName, user.version, user.roles.size()))
            .where(user.email.value.equalsIgnoreCase(userEmail.value()))
            .fetchOne(),
        userEmail);
  }

  public List<UserInfoProjection> getUsersInfo() {
    return select(
            new QUserInfoProjection(
                user.id, user.email, user.fullName, user.version, user.roles.size()))
        .fetch();
  }
}
