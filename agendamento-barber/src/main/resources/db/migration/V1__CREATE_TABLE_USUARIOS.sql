create table usuarios (
    id bigint generated always as identity primary key,
    email varchar(255) not null unique,
    senha varchar(255) not null,
    role varchar(20) not null,
    ativo boolean not null default true
);