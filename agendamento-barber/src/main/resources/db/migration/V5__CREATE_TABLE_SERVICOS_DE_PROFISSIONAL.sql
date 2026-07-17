create table servicos_de_profissional (
    servico_id bigint,
    profissional_id bigint,
    foreign key (servico_id) references servicos(id),
    foreign key (profissional_id) references profissionais(id),
    primary key (profissional_id, servico_id)
);