package com.troyandev.retail.bctx.pricing.application.store;

import java.text.MessageFormat;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.pricing.application.ext.BasicExtSvc;
import com.troyandev.retail.bctx.pricing.application.ext.VendorExtSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOptionRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.bctx.pricing.domain.model.store.StoreFactory;
import com.troyandev.retail.bctx.pricing.domain.model.store.StoreRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class StoreAppSvc implements ApplicationService {

  private final StoreRepository storeRepository;
  private final DeliveryOptionRepository deliveryOptionRepository;
  private final StoreMapper storeResponseMapper;
  private final StoreFactory storeFactory;
  private final VendorExtSvc vendorExtSvc;
  private final BasicExtSvc addressExtSvc;
  private final ImageExtSvc imageService;

  StoreAppSvc(
      StoreRepository storeRepository,
      StoreMapper storeResponseMapper,
      StoreFactory storeFactory,
      VendorExtSvc vendorExtSvc,
      BasicExtSvc addressExtSvc,
      ImageExtSvc imageService,
      DeliveryOptionRepository deliveryOptionRepository) {
    this.storeRepository = storeRepository;
    this.storeResponseMapper = storeResponseMapper;
    this.storeFactory = storeFactory;
    this.vendorExtSvc = vendorExtSvc;
    this.addressExtSvc = addressExtSvc;
    this.imageService = imageService;
    this.deliveryOptionRepository = deliveryOptionRepository;
  }

  public StoreId createStore(StoreAdressVendorCreationRequest creationComposite) {

    StoreAddressId addressId = addressExtSvc.addAddress(creationComposite.address());

    StoreVendorId vendorId = vendorExtSvc.addVendor(creationComposite.vendor());

    Store store = storeFactory.createStore(creationComposite.store(), addressId, vendorId);

    storeRepository.save(store);

    return store.getId();
  }

  public StoreId createStore(StoreAdressCreationRequest creationComposite) {

    StoreAddressId addressId = addressExtSvc.addAddress(creationComposite.address());

    Store store =
        storeFactory.createStore(
            creationComposite.store(), addressId, creationComposite.vendorId());

    storeRepository.save(store);
    return store.getId();
  }

  public List<StoreAppComposite> getAllStores() {
    List<StoreProjection> stores = storeRepository.findAll();
    return getStores(stores);
  }

  private List<StoreAppComposite> getStores(List<StoreProjection> stores) {
    List<VendorProjection> vendors = getVendors(stores);
    List<AddressProjection> addresses = getAddresses(stores);
    return stores.stream().map(store -> mapToStore(store, addresses, vendors)).toList();
  }

  public List<StoreAppComposite> getStores(StoreVendorId vendorId) {
    List<StoreProjection> stores = storeRepository.listStores(vendorId);
    VendorProjection vendor = vendorExtSvc.findById(vendorId);
    return stores.stream().map(s -> mapToStoreAppComposite(s, vendor)).toList();
  }

  private StoreAppComposite mapToStore(
      StoreProjection store, VendorProjection vendor, AddressProjection address) {
    Optional<ImageUrl> imageUrl = imageService.getImageUrl(store.imageKey());
    return storeResponseMapper.toStoreAppComposite(store, address, vendor, imageUrl.orElse(null));
  }

  private StoreAppComposite mapToStore(
      StoreProjection store, List<AddressProjection> addresses, List<VendorProjection> vendors) {
    VendorProjection vendor = getVendorById(store.vendorId().toVendorId(), vendors).orElseThrow();
    AddressProjection address = getAddressById(store.addressId(), addresses).orElseThrow();

    return mapToStore(store, vendor, address);
  }

  public List<StoreAppComposite> getStoreDetails(List<StoreId> id) {
    List<StoreProjection> stores = storeRepository.findByIds(id);
    return getStores(stores);
  }

  private List<VendorProjection> getVendors(List<StoreProjection> stores) {
    List<StoreVendorId> vendorIds = stores.stream().map(StoreProjection::vendorId).toList();
    return vendorExtSvc.list(vendorIds);
  }

  private List<AddressProjection> getAddresses(List<StoreProjection> stores) {
    Set<AddressId> addressIds =
        stores.stream()
            .map(StoreProjection::addressId)
            .map(StoreAddressId::toAddressId)
            .collect(Collectors.toSet());
    return addressExtSvc.findAllById(addressIds);
  }

  private Optional<VendorProjection> getVendorById(
      VendorId vendorId, List<VendorProjection> vendors) {
    return vendors.stream().filter(vendor -> vendor.id().equals(vendorId)).findFirst();
  }

  private Optional<AddressProjection> getAddressById(
      StoreAddressId addressId, List<AddressProjection> addresses) {
    return addresses.stream().filter(address -> addressId.equals(address.id())).findFirst();
  }

  public StoreAppComposite getStore(StoreId storeId) {

    checkIfStoreExists(storeId);

    StoreProjection store = storeRepository.findStoreById(storeId);
    VendorProjection vendor = vendorExtSvc.findById(store.vendorId());

    return mapToStoreAppComposite(store, vendor);
  }

  private StoreAppComposite mapToStoreAppComposite(StoreProjection store, VendorProjection vendor) {
    AddressProjection address = addressExtSvc.findAdress(store.addressId());
    return mapToStore(store, vendor, address);
  }

  private void checkIfStoreExists(StoreId storeId) {
    if (!storeRepository.exists(storeId)) {
      throw new ValidationException("Store with " + storeId + " not exists");
    }
  }

  public List<StoreDeliveryOptionProjection> getStoreDeliveryOptions(StoreId storeId) {
    return deliveryOptionRepository.list(storeId);
  }

  public void attachDeliveryOption(StoreId storeId, AttachDeliveryOptionToStoreRequest request) {
    DeliveryOption deliveryOption = deliveryOptionRepository.findById(request.deliveryOptionId());
    Store store = storeRepository.findById(storeId, request.storeVersion());
    store.attachDeliveryOption(deliveryOption);
  }

  public void detachDeliveryOption(StoreId storeId, DetachDeliveryOptionFromStoreRequest request) {
    Store store = storeRepository.findById(storeId, request.storeVersion());
    boolean removed = store.detachDeliveryOption(request.deliveryOptionId());

    if (!removed) {
      throw new ValidationException(
          MessageFormat.format(
              "Can't remove {0} for store with {1} as store doesn't has such delivery option",
              request.deliveryOptionId(), storeId));
    }
  }

  public StoreId updateStore(StoreId storeId, StoreUpdateRequest request) {
    Store store = storeRepository.findById(storeId, request.version());
    store.update(
        request.name(),
        request.description(),
        request.phoneNumber(),
        request.imageKey(),
        request.active(),
        request.type());
    return storeId;
  }

  public StoreProjection findStoreById(StoreId storeId) {
    checkIfStoreExists(storeId);
    return storeRepository.findStoreById(storeId);
  }

  public boolean isStoreExist(StoreId storeId) {
    return storeRepository.exists(storeId);
  }
}
