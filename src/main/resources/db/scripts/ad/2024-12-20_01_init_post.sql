create schema ad;

CREATE TABLE "ad"."post" (
    id SERIAL NOT NULL PRIMARY KEY,
    title TEXT NOT NULL,
    body TEXT NULL,
    image_key varchar(36) NULL,
    status VARCHAR(50) NOT NULL,
    read_only boolean NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by TEXT NOT NULL,
    updated_at TIMESTAMP NULL,
    updated_by TEXT NULL,
    version INT4 NOT NULL
);