create table profissionais (
    id bigint generated always as identity primary key,
    nome varchar(255) not null,
    telefone varchar(255) not null,
    cpf varchar(20) not null unique,
    endereco varchar(255),
    usuario_id bigint unique,
    foreign key (usuario_id) references usuarios(id)
);