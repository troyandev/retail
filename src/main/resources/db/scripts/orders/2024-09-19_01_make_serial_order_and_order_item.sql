-- drop foreign key

ALTER TABLE orders.order_item
DROP CONSTRAINT "order_item_orders-order_id_fkey";

-- order table
ALTER TABLE orders."order"
DROP COLUMN id;

ALTER TABLE orders."order"
ADD COLUMN id SERIAL NOT NULL PRIMARY KEY;

ALTER TABLE orders."order"
ALTER COLUMN "customer-customer_id" SET DATA TYPE INT;

-- order item table

ALTER TABLE orders.order_item
DROP COLUMN id;

ALTER TABLE orders.order_item
ADD COLUMN id SERIAL NOT NULL PRIMARY KEY;

ALTER TABLE orders.order_item
ALTER COLUMN "order_id" SET DATA TYPE INT;

-- add foreign key
ALTER TABLE orders.order_item
ADD CONSTRAINT "order_item_orders-order_id_fkey"
FOREIGN KEY ("order_id") REFERENCES orders."order"(id);