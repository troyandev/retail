CREATE TABLE core."privilege" (
    
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) not null UNIQUE,
    description text not null,

    created_at TIMESTAMP NOT NULL,
    created_by text NOT NULL,
    
    updated_at TIMESTAMP,
    updated_by text,
    
    "version" int NOT NULL 
);

CREATE TABLE core.role_privilege (
    privilege_id int NOT NULL REFERENCES core.privilege (id),
    role_id int NOT NULL REFERENCES core.role (id),
    PRIMARY KEY (privilege_id, role_id)
);