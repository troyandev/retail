ALTER TABLE basic.address
ALTER COLUMN latitude DROP NOT NULL;

ALTER TABLE basic.address
RENAME COLUMN longtitude TO longitude;

ALTER TABLE basic.address
ALTER COLUMN longitude DROP NOT NULL;