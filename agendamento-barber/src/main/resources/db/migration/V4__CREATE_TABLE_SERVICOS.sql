create table servicos (
    id bigint generated always as identity primary key,
    nome varchar(255) not null,
    preco decimal(10,2) not null,
    tempo_do_servico bigint not null
);