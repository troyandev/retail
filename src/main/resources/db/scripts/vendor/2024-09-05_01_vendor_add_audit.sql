alter table vendor.vendor
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table vendor.vendor
ADD COLUMN created_by text NOT NULL;

alter table vendor.vendor
ADD COLUMN updated_at TIMESTAMP;

alter table vendor.vendor
ADD COLUMN updated_by text;
   
alter table vendor.vendor
ADD COLUMN "version" int NOT NULL;