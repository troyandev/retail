alter table orders.order_item
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table orders.order_item
ADD COLUMN created_by text NOT NULL;

alter table orders.order_item
ADD  updated_at TIMESTAMP;

alter table orders.order_item
ADD  updated_by text;
   
alter table orders.order_item
ADD  "version" int NOT NULL;