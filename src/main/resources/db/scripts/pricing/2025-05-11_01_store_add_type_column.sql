ALTER TABLE pricing.store ADD "type" varchar(10) NULL;

UPDATE pricing.store SET "type" = 'STATIC' WHERE "type" IS NULL;

ALTER TABLE pricing.store ALTER COLUMN "type" SET NOT NULL;