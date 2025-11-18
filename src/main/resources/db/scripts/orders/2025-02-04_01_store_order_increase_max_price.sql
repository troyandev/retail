ALTER TABLE orders.store_order ALTER COLUMN price TYPE numeric(8, 2) USING price::numeric(8, 2);
ALTER TABLE orders.order ALTER COLUMN price TYPE numeric(8, 2) USING price::numeric(8, 2);

