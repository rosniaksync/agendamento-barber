package dev.gabriel.agendamento_barber.dto.AgendamentoDto;

import java.time.LocalDateTime;
import java.util.List;

public record AgendamentoCriadoEventDto(

        String nomeCliente,

        String nomeProfissional,

        LocalDateTime dataHora,

        List<String> servicos
) {}