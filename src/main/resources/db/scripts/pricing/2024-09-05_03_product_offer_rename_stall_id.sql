alter table pricing.product_offer
RENAME COLUMN "pricing-stall_id" to stall_Id;

alter table pricing.product_offer
RENAME COLUMN "pricing-product_unit_id" to product_unit_id;