ALTER TABLE pricing.product_offer
DROP CONSTRAINT "product_offer_pricing-stall_id_fkey";

ALTER TABLE pricing.stall
DROP COLUMN id;

ALTER TABLE pricing.stall
ADD COLUMN id SERIAL NOT NULL PRIMARY KEY;

ALTER TABLE pricing.product_offer
ALTER COLUMN "stall_id" SET DATA TYPE INT;

ALTER TABLE pricing.product_offer
ADD CONSTRAINT "product_offer_stall_id_fkey"
FOREIGN KEY ("stall_id") REFERENCES pricing.stall(id);