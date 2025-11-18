CREATE TABLE pricing.store_delivery_option (
    store_id int NOT NULL REFERENCES pricing.store (id),
    delivery_option_id int NOT NULL REFERENCES pricing.delivery_option (id),
    PRIMARY KEY (store_id, delivery_option_id)
);