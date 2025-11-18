insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "image_key", "phone_number", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

 values 
 (1, 'stall', 'Stall description', true, 1, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',123456789, 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null),
 (2, 'stall2', 'Stall description', true, 1, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422',123456789, 'PRIVATE',
 1, NOW(), 'test@mail.com',null, null);
 
insert into pricing.delivery_option(id, "name", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'delivery', 'Delivery description', 10.01,
1, NOW(),'test@mail.com',null, null),
(2, 'delivery', 'Delivery description', 10.01,
1, NOW(),'test@mail.com',null, null);

insert into pricing.store_delivery_option("store_id", "delivery_option_id")
values
(1, 1),
(2, 2);