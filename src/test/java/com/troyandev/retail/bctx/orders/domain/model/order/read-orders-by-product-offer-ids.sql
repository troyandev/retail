insert into "orders"."order"("id", "customer-customer_id", "order_date", "status", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values (1, 1, '2024-08-17', 'Pending', 'Order description',110.01,
1, NOW(), 'test@mail.com',null, null);

insert into "orders".store_order("id", "order_id", "status", "description", "vendor-vendor_id", "pricing-store_id",
"pricing-delivery_option_id","basic-delivery_address_id","pricing-delivery_name", "pricing-delivery_description","pricing-delivery_price", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, 'Pending', 'Store order description',1,1,
1,2, 'delivery', 'Delivery description', 10.01, 110.01,
1, NOW(), 'test@mail.com',null, null);


-- vendor id is not 1
insert into "orders"."order"("id", "customer-customer_id", "order_date", "status", "description","price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values (3, 2, '2024-08-17', 'Pending', 'Order for Test User description',110.01,
1, NOW(), 'test@mail.com',null, null);

insert into "orders".store_order("id", "order_id", "status", "description", "vendor-vendor_id", "pricing-store_id",
"pricing-delivery_option_id","basic-delivery_address_id","pricing-delivery_name", "pricing-delivery_description","pricing-delivery_price", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(2, 1, 'Pending', 'Store order description',2,1,
1,2, 'delivery', 'Delivery description', 10.01, 110.01,
1, NOW(), 'test@mail.com',null, null);