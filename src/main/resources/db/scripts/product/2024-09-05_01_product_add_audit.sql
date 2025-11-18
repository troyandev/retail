alter table product.product
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table product.product
ADD COLUMN created_by text NOT NULL;

alter table product.product
ADD COLUMN updated_at TIMESTAMP;

alter table product.product
ADD COLUMN updated_by text;
   
alter table product.product
ADD COLUMN "version" int NOT NULL;