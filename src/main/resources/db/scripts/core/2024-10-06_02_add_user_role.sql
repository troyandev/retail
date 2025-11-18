ALTER TABLE core.user ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE core.user_id_seq;

ALTER TABLE core.user ALTER COLUMN id TYPE INT USING id::INT;
CREATE SEQUENCE core.user_id_seq MAXVALUE 2147483647;
ALTER TABLE core.user ALTER COLUMN id SET DEFAULT nextval('core.user_id_seq');
alter table core.user add primary key (id);
SELECT setval('core.user_id_seq', (SELECT MAX(id) FROM core.user));


CREATE TABLE core.user_role (
    user_id int NOT NULL REFERENCES core.user (id),
    role_id int NOT NULL REFERENCES core.role (id),
    PRIMARY KEY (user_id, role_id)
);