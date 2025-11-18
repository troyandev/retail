UPDATE pricing.product_offer SET read_only = 'false' where read_only is null;
ALTER TABLE pricing.product_offer ALTER COLUMN "read_only" set NOT NULL;