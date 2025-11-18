insert into product.product(id, "name", "description", "pricing_store_id",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'apple', 'red apples', 1,
1, NOW(), 'test@mail.com',null, null),
(2, 'orange', 'sweet orange', 2,
1, NOW(), 'test@mail.com',null, null);

