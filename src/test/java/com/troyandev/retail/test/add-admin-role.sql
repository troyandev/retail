insert into core."role" (id,name,description,created_at,created_by,"version") VALUES
(1,'ROLE_ADMIN','Administrator role', now(),'test@mail.com', 1);

insert into "core".user_role (user_id, role_id)
select u.id, 1 from "core"."user" u where u.email = 'test@mail.com';