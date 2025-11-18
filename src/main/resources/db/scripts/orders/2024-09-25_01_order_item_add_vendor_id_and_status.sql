alter table "orders".order_item
ADD COLUMN status VARCHAR(50);

alter table "orders".order_item
ADD COLUMN "vendor-vendor_id" INT NOT NULL;