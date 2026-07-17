create table itens_agendamento (
    id bigint generated always as identity primary key,
    agendamento_id bigint not null,
    servico_id bigint not null,
    valor_unitario decimal(10,2) not null,
    duracao bigint not null,
    foreign key (agendamento_id) references agendamentos(id),
    foreign key (servico_id) references servicos(id)
);