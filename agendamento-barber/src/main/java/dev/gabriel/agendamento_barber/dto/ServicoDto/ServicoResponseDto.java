package dev.gabriel.agendamento_barber.dto.ServicoDto;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResumoDto;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public record ServicoResponseDto(

        Long id,

        String nome,

        BigDecimal preco,

        Duration tempoDoServico,

        List<ProfissionalResumoDto> profissionaisDoServico) {}