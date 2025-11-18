CREATE TABLE "orders"."store_order" (
    id SERIAL NOT NULL PRIMARY KEY,
    status VARCHAR(50),
    description TEXT,
    order_id int not null,
    "vendor-vendor_id" int not null,
    "pricing-store_id" int not null,
    created_at timestamp NOT NULL,
    created_by text NOT NULL,
    updated_at timestamp NULL,
    updated_by text NULL,
    "version" int4 NOT NULL,
    FOREIGN KEY ("order_id") REFERENCES "orders"."order" (id) ON DELETE RESTRICT
);


alter table orders.order_item
RENAME COLUMN "order_id" to store_order_id;

ALTER table  orders.order_item 
    DROP CONSTRAINT "order_item_orders-order_id_fkey",
    ADD CONSTRAINT "order_item_orders-store_order_id_fkey" 
    FOREIGN KEY (store_order_id) REFERENCES orders.store_order(id) ON DELETE RESTRICT;
    
alter table orders.order_item
    DROP COLUMN "vendor-vendor_id";