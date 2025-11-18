INSERT INTO ad.post (id, title, body, image_key, status, read_only, "pricing-store_id",
version, created_at, created_by, updated_at, updated_by)
VALUES
    (1, 'Test Post Title', 'Test post body content', null, 'UNPUBLISHED', false, 1,
    1, NOW(), 'test@mail.com', NULL, NULL);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "phone_number", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'fruity', 'Fruit store description', true, 1, 1, 123456789, 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null),
 (2, 'vegetables', 'Vegetable store description', true, 2, 1, 123456781, 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null);