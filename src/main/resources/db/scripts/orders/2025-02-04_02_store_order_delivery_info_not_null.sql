alter table orders.store_order
alter column "pricing-delivery_name" SET NOT NULL;

alter table orders.store_order
alter column "pricing-delivery_price" SET NOT NULL;

alter table orders.store_order
alter column "price" SET NOT NULL;

alter table orders.order
alter column "price" SET NOT NULL;
