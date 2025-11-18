ALTER TABLE pricing.stall RENAME TO store;
ALTER TABLE pricing.product_offer RENAME COLUMN stall_id TO store_id;
ALTER SEQUENCE pricing.stall_id_seq RENAME TO store_id_seq;