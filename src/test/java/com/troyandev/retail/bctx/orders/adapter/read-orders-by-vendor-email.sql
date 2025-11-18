INSERT INTO customer.CUSTOMER("id","name","email","phone_number", "basic-address_id",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1,'User', 'test@gmail.com', 1111111, 1,
1, NOW(), 'test@mail.com',null, null);

INSERT INTO basic.address(id, country, city, address_line_1, address_line_2, postal_code, latitude, longitude,
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1,'Poland', 'Warszawa', 'Bluszczańska 61', 'lokal U3', '00-712', 52.20890, 21.06631,
1, NOW(), 'test@mail.com',null, null),
(2,'Poland', 'Warszawa', 'Delivery street', 'delivery house', '00-712', 52.12345, 21.01234,
1, NOW(), 'test@mail.com',null, null);


insert into vendor.vendor(id, "name", phone_number, "email",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'vendor', 1111111, 'test@mail.com',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.product_unit(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'kg', 'Kilograms',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.store(id, "name", "description", active, "vendor-vendor_id", "basic-address_id", "image_key", "type",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'store', 'Store description', true, 1, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422', 'STATIC',
1, NOW(), 'test@mail.com',null, null);

insert into product.product(id, "name", "description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'apple', 'red apples',
1, NOW(), 'test@mail.com',null, null);

insert into pricing.product_offer(id, "product-product_id","product-product_name", "product-product_description", "store_id","description", "price", "active", "product_unit_id", "image_key", "read_only",
"version", "created_at", "created_by", "updated_at", "updated_by")
values
(1, 1,'apple', 'red apples', 1 , 'Product offer description', 10, true, 1, '8a47d0d4-bd10-4ee8-af8e-0c0a62b88422', false,
1, NOW(), 'test@mail.com',null, null);

insert into "orders"."order"("id", "customer-customer_id", "order_date", "status", "description","price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values (1, 1, '2024-08-17', 'Pending', 'Order description',110.01,
1, NOW(), 'test@mail.com',null, null);

insert into pricing.delivery_option(id, "name", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'delivery', 'Delivery description', 10.01,
1, NOW(),'test@mail.com',null, null),
(2, 'delivery', 'Delivery description', 0,
1, NOW(),'test@mail.com',null, null);

insert into orders.store_order("id", "order_id", "status", "description", "vendor-vendor_id", "pricing-store_id",
"pricing-delivery_option_id","basic-delivery_address_id","pricing-delivery_name", "pricing-delivery_description","pricing-delivery_price", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, 'PENDING', 'Store order description',1,1,
1,2, 'delivery', 'Delivery description', 10.01, 110.01,
1, NOW(), 'test@mail.com',null, null),
(2, 1, 'PENDING', null,1,1,
2,null,'delivery', 'Delivery description', 0, 100,
1, NOW(), 'test@mail.com',null, null);

insert into orders.order_item("id","store_order_id", "pricing-product_offer_id", "quantity", "status", 
"price", "pricing-product_offer_price","product-product_description", "product-product_id", "product-product_name", "product-product_unit_description", "product-product_unit_name", "pricing-product_offer_description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, 1, 10, null,
 100,10,'red apples', 1, 'apple', 'Kilograms', 'kg', 'Product offer description',
1, NOW(), 'test@mail.com',null, null),
(2, 2, 1, 10, null, 
100,10,'red apples', 1, 'apple', 'Kilograms', 'kg', 'Product offer description',
1, NOW(), 'test@mail.com',null, null);
