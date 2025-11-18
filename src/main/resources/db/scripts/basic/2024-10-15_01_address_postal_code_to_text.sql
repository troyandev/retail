ALTER TABLE basic.address
ALTER COLUMN postal_code TYPE TEXT USING postal_code::TEXT;