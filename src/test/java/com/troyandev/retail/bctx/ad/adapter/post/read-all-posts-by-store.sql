INSERT INTO ad.post (id, title, body, image_key,
status, read_only, "pricing-store_id",
version, created_at, created_by, updated_at, updated_by)
VALUES
    (1, 'Test Post Title', 'Test post body content', null,
    'PUBLISHED', true, 1,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (2, 'Draft Post Title', 'Draft post body content', null,
    'UNPUBLISHED', false, 1,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (3, 'Post Vegetables', 'Post Vegetables Description', null,
    'PUBLISHED', true, 2,
    1, NOW(), 'test@mail.com', NULL, NULL),
    (4, 'Post Fruits', 'Post Fruits Description', null,
    'UNPUBLISHED', true, 2,
    1, NOW(), 'test@mail.com', NULL, NULL);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "phone_number", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'fruity', 'Fruit store description', true, 1, 1, 123456789, 'STATIC',
 1, NOW(), 'test@mail.com',null, null),
 (2, 'vegetables', 'Vegetable store description', true, 2, 1, 123456781, 'STATIC',
 1, NOW(), 'test@mail.com',null, null);
