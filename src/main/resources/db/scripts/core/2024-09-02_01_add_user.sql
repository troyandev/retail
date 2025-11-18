create schema core;



CREATE TABLE core.user (
    id BIGSERIAL,
    email VARCHAR(100) not null,
    full_name VARCHAR(100) not null,
    password VARCHAR(100) not null,
    created_at TIMESTAMP NOT NULL,
    created_by text NOT NULL,
    
    updated_at TIMESTAMP,
    updated_by text,
    
    "version" int NOT NULL 
);