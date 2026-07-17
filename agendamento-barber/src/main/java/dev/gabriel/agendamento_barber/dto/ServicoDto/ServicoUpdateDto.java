package dev.gabriel.agendamento_barber.dto.ServicoDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public record ServicoUpdateDto(

        @Size(min = 3)
        String nome,

        @DecimalMin("0.01")
        BigDecimal preco,

        Duration tempoDoServico,

        List<Long> profissionaisIds) {}