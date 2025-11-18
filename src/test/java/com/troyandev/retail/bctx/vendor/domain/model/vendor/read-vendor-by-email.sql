insert into vendor.vendor(id, "name", phone_number, "email",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(1, 'vendor', 1111111, 'vendor@gmail.com',
1, NOW(), 'test@mail.com',null, null);

-- email != vendor@gmail.com
insert into vendor.vendor(id, "name", phone_number, "email",
"version", "created_at", "created_by", "updated_at", "updated_by")

values
(2, 'vendor', 1111111, 'vendor2@gmail.com',
1, NOW(), 'test@mail.com',null, null);