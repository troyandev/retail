alter table orders.store_order
add column "pricing-delivery_option_id" int default -1;

alter table orders.store_order
add column "basic-delivery_address_id" int NULL;