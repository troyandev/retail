insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "phone_number", "image_key", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'stall', 'Stall description', true, 1, 1, 123456789, '12345123451-12345123451-12345123451', 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null),
 (2, 'stall1', 'Stall1 description', true, 2, 1, 123456781, '12345123451-12345123451-12345123452', 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null);

 insert into vendor.vendor(id, "name", phone_number, "email",
 "version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'vendor', 1111111, 'vendor@gmail.com',
 1, NOW(), 'test@mail.com',null, null),
  (2, 'vendor1', 1111111, 'vendor1@gmail.com',
 1, NOW(), 'test@mail.com',null, null);

 INSERT INTO basic.address
 (id, country, city, address_line_1, address_line_2, postal_code, latitude, longitude,
 created_at, created_by, updated_at, updated_by, "version")

 VALUES(1, 'Poland', 'Wroclaw', 'wyspa Słodowa', '7', '50-266', 51.11614, 52.99024,
 '2024-09-13 00:00:00.000', 'test@mail.com', NULL, NULL, 1);