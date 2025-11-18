CREATE TABLE core."role" (
    
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) not null UNIQUE,
    description text not null,

    created_at TIMESTAMP NOT NULL,
    created_by text NOT NULL,
    
    updated_at TIMESTAMP,
    updated_by text,
    
    "version" int NOT NULL 
);