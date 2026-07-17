package dev.gabriel.agendamento_barber.dto.ClienteDto;

import jakarta.validation.constraints.Size;

public record ClienteUpdateDto(

        @Size(min = 3)
        String nome,

        @Size(min = 8)
        String telefone,

        @Size(min = 14, max = 14)
        String cpf) {}