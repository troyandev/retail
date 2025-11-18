package com.troyandev.retail.bctx.basic.adapter.address;

import java.util.List;
import java.util.Set;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

import com.troyandev.retail.bctx.basic.application.address.AddressAppSvc;
import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RequestMapping("address")
@RestController
public class AddressController implements ApiController {

  private final AddressAppSvc addressAppSvc;

  AddressController(AddressAppSvc addressAppSvc) {
    this.addressAppSvc = addressAppSvc;
  }

  @Hidden
  @PostMapping
  @Transactional
  public AddressId addAddress(
      @Valid @RequestBody AddressCreationComposite addressCreationComposite) {
    return addressAppSvc.createAddress(addressCreationComposite);
  }

  @Hidden
  @GetMapping
  public List<AddressProjection> findAllById(@Valid @RequestBody Set<AddressId> addressIds) {
    return addressAppSvc.list(addressIds);
  }

  @Hidden
  public AddressProjection getAddress(@Valid AddressId addressIds) {
    return addressAppSvc.find(addressIds);
  }

  @Hidden
  @GetMapping("{id}/exists")
  public boolean exists(@Valid @PathVariable AddressId id) {
    return addressAppSvc.exists(id);
  }
}
