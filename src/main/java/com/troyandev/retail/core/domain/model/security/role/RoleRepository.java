package com.troyandev.retail.core.domain.model.security.role;

import static com.troyandev.retail.core.domain.model.security.role.QRole.role;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;
import com.troyandev.retail.core.domain.model.composite.QRoleProjection;
import com.troyandev.retail.core.domain.model.composite.RoleProjection;

@Repository
public class RoleRepository extends AbstractDomainRepository<Role, RoleId> {

  protected RoleRepository() {
    super(role, role.id);
  }

  public List<RoleProjection> getAll() {
    return select(
            new QRoleProjection(
                role.id, role.name, role.description, role.version, role.privileges.size()))
        .fetch();
  }

  public boolean exists(RoleName name) {
    return select(role.id).where(role.name.eq(name)).fetchOne() != null;
  }

  public Role find(RoleName roleName) {
    return checkExistent(select(role).where(role.name.eq(roleName)).fetchOne(), roleName);
  }
}
