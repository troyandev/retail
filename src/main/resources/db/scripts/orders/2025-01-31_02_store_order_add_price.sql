alter table orders.store_order
add column "price" DECIMAL(6, 2) NULL;

alter table orders.order
add column "price" DECIMAL(6, 2) NULL;