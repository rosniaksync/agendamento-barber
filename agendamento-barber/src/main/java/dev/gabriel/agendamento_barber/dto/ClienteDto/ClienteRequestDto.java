package dev.gabriel.agendamento_barber.dto.ClienteDto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDto(

        @NotBlank
        String nome,

        @NotBlank
        String telefone,

        @NotBlank
        String cpf) {}