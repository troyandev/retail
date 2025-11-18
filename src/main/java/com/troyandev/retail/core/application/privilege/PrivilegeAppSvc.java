package com.troyandev.retail.core.application.privilege;

import java.util.List;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.domain.model.composite.PrivilegeProjection;
import com.troyandev.retail.core.domain.model.security.privilege.Privilege;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeFactory;
import com.troyandev.retail.core.domain.model.security.privilege.PrivilegeRepository;

@Service
public class PrivilegeAppSvc implements ApplicationService {

  private final PrivilegeFactory factory;
  private final PrivilegeRepository repository;

  PrivilegeAppSvc(PrivilegeFactory factory, PrivilegeRepository repository) {
    this.factory = factory;
    this.repository = repository;
  }

  public List<PrivilegeProjection> getAllPrivileges() {
    return repository.getAll();
  }

  public void create(PrivilegeCreateRequest request) {

    if (repository.exists(request.name())) {
      throw new ValidationException("Privilage with name: " + request.name() + " already exists");
    }

    Privilege privilege = factory.create(request.name(), request.description());
    repository.save(privilege);
  }
}
