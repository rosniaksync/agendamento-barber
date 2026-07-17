package dev.gabriel.agendamento_barber.dto.ProfissionalDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ProfissionalRequestDto(

        @NotBlank
        String nome,

        @NotBlank
        String telefone,

        @NotBlank
        String cpf,

        String endereco,

        @NotEmpty
        List<Long> servicoId) {}