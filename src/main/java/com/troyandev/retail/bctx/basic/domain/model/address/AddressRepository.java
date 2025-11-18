package com.troyandev.retail.bctx.basic.domain.model.address;

import static com.troyandev.retail.bctx.basic.domain.model.address.QAddress.address;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.composite.QAddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class AddressRepository extends AbstractDomainRepository<Address, AddressId> {

  AddressRepository() {
    super(address, address.id);
  }

  public List<AddressProjection> findAllById(Set<AddressId> addressIds) {
    return select(
            new QAddressProjection(
                address.id,
                address.country,
                address.city,
                address.postalCode,
                address.addressLine1,
                address.addressLine2,
                address.location))
        .where(address.id.in(addressIds))
        .fetch();
  }

  public AddressProjection find(AddressId addressIds) {
    return checkExistent(
        select(
                new QAddressProjection(
                    address.id,
                    address.country,
                    address.city,
                    address.postalCode,
                    address.addressLine1,
                    address.addressLine2,
                    address.location))
            .where(address.id.in(addressIds))
            .fetchOne(),
        addressIds);
  }

  public boolean exists(AddressId addressId) {
    return select(address.id).where(address.id.eq(addressId)).fetchOne() != null;
  }
}
