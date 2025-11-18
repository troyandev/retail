INSERT INTO customer.CUSTOMER("id","name","email","phone_number", "basic-address_id",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1,'TestUser', 'test@mail.com', 1111111, 1,
1, NOW(), 'test@mail.com',null, null);

insert into pricing.delivery_option(id, "name", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'delivery', 'Delivery description', 10.01,
1, NOW(),'test@mail.com',null, null);

insert into pricing.product_unit(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'kg', 'Kilograms',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "image_key", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'store1', 'Store1 description', true, 1, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422', 'STATIC',
1, NOW(), 'test@mail.com',null, null),
(2, 'store2', 'Store2 description', true, 2, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422', 'STATIC',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.product_offer(id, "product-product_id","product-product_name", "product-product_description", "store_id","description", "price", "active", "product_unit_id", "image_key", "read_only",
"version", "created_at", "created_by", "updated_at", "updated_by")
values
(1, 1,'apple','red apples', 1 , 'Product offer description', 10, true, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',false,
1, NOW(), 'test@mail.com',null, null),
(2, 2,'grapes','green grapes', 2 , 'Product offer description', 15, true, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422', false,
1, NOW(), 'test@mail.com',null, null);
