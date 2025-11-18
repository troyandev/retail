ALTER TABLE pricing.product_offer RENAME COLUMN image_url TO image_key;
ALTER TABLE pricing.product_offer ALTER COLUMN image_key TYPE varchar(36) USING image_key::varchar(36);