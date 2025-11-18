alter table orders.order_item
add column "product-product_description" text NULL;

alter table orders.order_item
add column "product-product_id" int NULL;

alter table orders.order_item
add column "product-product_name" varchar(100) NULL;

alter table orders.order_item
add column "product-product_unit_description" text NULL;

alter table orders.order_item
add column "product-product_unit_name" varchar(100) NULL;

alter table orders.order_item
add column "pricing-product_offer_description" text NULL;

alter table orders.order_item
add column "pricing-product_offer_price" DECIMAL(6, 2) NULL;

alter table orders.order_item
add column "price" DECIMAL(6, 2) NULL;
