alter table orders.order
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table orders.order
ADD COLUMN created_by text NOT NULL;

alter table orders.order
ADD  updated_at TIMESTAMP;

alter table orders.order
ADD  updated_by text;
   
alter table orders.order
ADD  "version" int NOT NULL;