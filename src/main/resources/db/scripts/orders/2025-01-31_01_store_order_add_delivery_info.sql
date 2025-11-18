alter table orders.store_order
add column "pricing-delivery_description" text NULL;

alter table orders.store_order
add column "pricing-delivery_name" varchar(100) NULL;

alter table orders.store_order
add column "pricing-delivery_price" DECIMAL(6, 2) NULL;