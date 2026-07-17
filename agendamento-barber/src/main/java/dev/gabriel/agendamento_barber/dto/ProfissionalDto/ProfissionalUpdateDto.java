package dev.gabriel.agendamento_barber.dto.ProfissionalDto;

import jakarta.validation.constraints.Size;
import java.util.List;

public record ProfissionalUpdateDto(

        @Size(min = 3)
        String nome,

        @Size(min = 8)
        String telefone,

        @Size(min = 14, max = 14)
        String cpf,

        String endereco,

        List<Long> servicoId) {}