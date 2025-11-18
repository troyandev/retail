insert into "orders"."order"("id", "customer-customer_id", "order_date", "status", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values (1, 1, '2024-08-17', 'Pending', 'Order description',10,
1, NOW(), 'test@mail.com',null, null);

-- customer id != 1
insert into "orders"."order"("id", "customer-customer_id", "order_date", "status", "description", "price",
"version", "created_at", "created_by", "updated_at", "updated_by")

values (2, 2, '2024-08-17', 'Pending', 'Order for Test User description',10,
1, NOW(), 'test@mail.com',null, null);