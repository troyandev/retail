package com.troyandev.retail.core.domain.model.security.privilege;

import static com.troyandev.retail.core.domain.model.security.privilege.QPrivilege.privilege;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;
import com.troyandev.retail.core.domain.model.composite.PrivilegeProjection;
import com.troyandev.retail.core.domain.model.composite.QPrivilegeProjection;

@Repository
public class PrivilegeRepository extends AbstractDomainRepository<Privilege, PrivilegeId> {

  protected PrivilegeRepository() {
    super(privilege, privilege.id);
  }

  public List<PrivilegeProjection> getAll() {
    return select(
            new QPrivilegeProjection(
                privilege.id, privilege.name, privilege.description, privilege.version))
        .fetch();
  }

  public boolean exists(PrivilegeName name) {
    return select(privilege.id).where(privilege.name.eq(name)).fetchOne() != null;
  }
}
