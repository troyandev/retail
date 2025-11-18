insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "phone_number", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'store', 'Store description', true, 1, 1, 123456789, 'STATIC',
 1, NOW(), 'test@mail.com',null, null);

 insert into vendor.vendor(id, "name", phone_number, "email",
 "version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1, 'vendor', 1111111, 'vendor@gmail.com',
 1, NOW(), 'test@mail.com',null, null);

 INSERT INTO basic.address
 (id, country, city, address_line_1, address_line_2, postal_code, latitude, longitude,
 created_at, created_by, updated_at, updated_by, "version")

 VALUES(1, 'Poland', 'Wroclaw', 'wyspa Słodowa', '7', '50-266', 51.11614, 52.99024,
 '2024-09-13 00:00:00.000', 'test@mail.com', NULL, NULL, 1);

 insert into "pricing"."delivery_option"(id, name, description, price,
 "version", "created_at", "created_by", "updated_at", "updated_by")

 values
 (1,'Standard Shipping', 'Standard delivery option', 100.00,
 1, NOW(), 'test@mail.com',null, null),
 (2,'Urgent Shipping', 'Urgent delivery option', 100.00,
  1, NOW(), 'test@mail.com',null, null);

 insert into "pricing"."store_delivery_option" (store_id, delivery_option_id)

 values
 (1, 1),
 (1, 2);