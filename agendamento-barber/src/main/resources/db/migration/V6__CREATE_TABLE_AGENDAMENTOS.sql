create table agendamentos (
    id bigint generated always as identity primary key,
    data_hora_inicio timestamp not null,
    cliente_id bigint not null,
    profissional_id bigint not null,
    foreign key (cliente_id) references clientes(id),
    foreign key (profissional_id) references profissionais(id)
);