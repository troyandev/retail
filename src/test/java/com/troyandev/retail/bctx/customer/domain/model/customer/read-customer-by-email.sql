INSERT INTO customer.CUSTOMER("id","name","email","phone_number", "basic-address_id",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1,'TestUser', 'test@gmail.com', 1111111, 1,
1, NOW(), 'test@mail.com',null, null);

-- email != test@gmail.com
INSERT INTO customer.CUSTOMER("id","name","email","phone_number", "basic-address_id",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(2,'SecondUser', 'test2@gmail.com', 22222222, 1,
1, NOW(), 'test@mail.com',null, null);