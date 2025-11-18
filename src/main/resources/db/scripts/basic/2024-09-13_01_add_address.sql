create schema basic;

create table basic.address(
id SERIAL not null,

country text not null,
city text not null,
address_line_1 text not null,
address_line_2 text,
postal_code int not null,
latitude decimal(7,5) not null,
longtitude decimal(7,5) not null,

created_at TIMESTAMP NOT NULL,
created_by text NOT NULL,
updated_at TIMESTAMP,
updated_by text,
"version" int not null
);