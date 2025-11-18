
insert into product.product(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'apple', 'red apples',
1, NOW(), 'test@mail.com',null, null);


insert into vendor.vendor(id, "name", phone_number, "email",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'vendor', 1111111, 'test@gmail.com',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.product_unit(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'kg', 'Kilograms',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'stall', 'Stall description', true, 1, 1, 'STATIC',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(2, 'orangeStall', 'Stall for oranges', true, 1, 1, 'STATIC',
1, NOW(), 'test@mail.com',null, null);


insert into pricing.product_offer(id, "product-product_id", "product-product_name", "product-product_description", "store_id","description", "price", "active", "image_key", "product_unit_id", "read_only",
"version", "created_at", "created_by", "updated_at", "updated_by")
values
(1, 1,'apple','red apples', 1 , 'Product offer description', 10, true, null, 1, false,
1, NOW(), 'test@mail.com',null, null),
(2, 1,'apple','red apples', 1 , 'Product offer description not active', 10, false, null, 1, false,
1, NOW(), 'test@mail.com',null, null),
(3, 1,'apple','red apples', 2 , 'sweet orange', 5, true, null, 1,false,
1, NOW(), 'test@mail.com',null, null);