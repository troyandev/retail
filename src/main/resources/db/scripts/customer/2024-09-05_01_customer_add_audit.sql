alter table customer.customer
ADD COLUMN created_at TIMESTAMP NOT NULL;

alter table customer.customer
ADD COLUMN created_by text NOT NULL;

alter table customer.customer
ADD  updated_at TIMESTAMP;

alter table customer.customer
ADD  updated_by text;
   
alter table customer.customer
ADD  "version" int NOT NULL;