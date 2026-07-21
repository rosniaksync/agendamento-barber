package dev.gabriel.notificacao_barber.dto;

import java.time.LocalDateTime;
import java.util.List;

public record AgendamentoCriadoEventDto(

        String nomeCliente,

        String nomeProfissional,

        LocalDateTime dataHora,

        List<String> servicos
) {}