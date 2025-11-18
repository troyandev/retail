ALTER TABLE pricing.product_offer
DROP COLUMN id;

ALTER TABLE pricing.product_offer
ADD COLUMN id SERIAL NOT NULL;