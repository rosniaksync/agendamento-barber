package dev.gabriel.agendamento_barber.dto.ServicoDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public record ServicoRequestDto(

        @NotBlank
        String nome,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal preco,

        @NotNull
        Duration tempoDoServico,

        List<Long> profissionaisIds) {}