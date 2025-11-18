insert into pricing.product_unit(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'kg', 'Kilograms',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id","basic-address_id", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'stall', 'Stall description', true, 1, 1, 'STATIC',
1, NOW(), 'test@mail.com',null, null);

insert into product.product(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'apple', 'red apples',
1, NOW(), 'test@mail.com',null, null);