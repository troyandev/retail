insert into "orders".order("id", "customer-customer_id", "order_date", "status", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, '2024-08-17', 'Pending', 'Order description', 1,
1, NOW(), 'test@mail.com',null, null);


insert into "orders".store_order("id", "order_id", "status", "description", "vendor-vendor_id", "pricing-store_id",
"pricing-delivery_option_id","basic-delivery_address_id","pricing-delivery_name", "pricing-delivery_description","pricing-delivery_price", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, 'PENDING', 'Store order description',1,1,
1,2, 'delivery', 'Delivery description', 10.01, 110.01,
1, NOW(), 'test@mail.com',null, null);


insert into "orders".order_item("id","store_order_id", "pricing-product_offer_id", "quantity","status",
"price", "pricing-product_offer_price","product-product_description", "product-product_id", "product-product_name", "product-product_unit_description", "product-product_unit_name", "pricing-product_offer_description",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 1, 1, 10, null,
 100,10,'red apples', 1, 'apple', 'Kilograms', 'kg', 'Product offer description',
1, NOW(), 'test@mail.com',null, null),
(2, 1, 2, 10, null, 
100,10,'red apples', 1, 'apple', 'Kilograms', 'kg', 'Product offer description',
1, NOW(), 'test@mail.com',null, null);