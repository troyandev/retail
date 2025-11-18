alter table pricing.product_unit
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table pricing.product_unit
ADD COLUMN created_by text NOT NULL;

alter table pricing.product_unit
ADD COLUMN updated_at TIMESTAMP;

alter table pricing.product_unit
ADD COLUMN updated_by text;
   
alter table pricing.product_unit
ADD COLUMN "version" int NOT NULL;
--
alter table pricing.stall
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table pricing.stall
ADD COLUMN created_by text NOT NULL;

alter table pricing.stall
ADD COLUMN updated_at TIMESTAMP;

alter table pricing.stall
ADD COLUMN updated_by text;
   
alter table pricing.stall
ADD COLUMN "version" int NOT NULL;
--
alter table pricing.product_offer
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table pricing.product_offer
ADD COLUMN created_by text NOT NULL;

alter table pricing.product_offer
ADD COLUMN updated_at TIMESTAMP;

alter table pricing.product_offer
ADD COLUMN updated_by text;
   
alter table pricing.product_offer
ADD COLUMN "version" int NOT NULL;