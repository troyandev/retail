CREATE TABLE "pricing"."delivery_option" (
    id SERIAL NOT NULL PRIMARY KEY,
    name TEXT NOT NULL,
    description TEXT NULL,
    price DECIMAL(6, 2) NOT NULL,
    
    created_at TIMESTAMP NOT NULL,
    created_by TEXT NOT NULL,
    updated_at TIMESTAMP NULL,
    updated_by TEXT NULL,
    version INTEGER NOT NULL
);