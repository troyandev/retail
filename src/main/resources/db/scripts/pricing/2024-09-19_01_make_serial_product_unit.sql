ALTER TABLE pricing.product_offer
DROP CONSTRAINT "product_offer_pricing-product_unit_id_fkey";

ALTER TABLE pricing.product_unit
DROP COLUMN id;

ALTER TABLE pricing.product_unit
ADD COLUMN id SERIAL NOT NULL PRIMARY KEY;

ALTER TABLE pricing.product_offer
ALTER COLUMN "product_unit_id" SET DATA TYPE INT;

ALTER TABLE pricing.product_offer
ADD CONSTRAINT "product_offer_product_unit_id_fkey"
FOREIGN KEY ("product_unit_id") REFERENCES pricing.product_unit(id);