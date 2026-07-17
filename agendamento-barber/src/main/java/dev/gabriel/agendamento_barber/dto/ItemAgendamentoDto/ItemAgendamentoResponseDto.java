package dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto;
import java.math.BigDecimal;
import java.time.Duration;

public record ItemAgendamentoResponseDto(
        Long id,
        Long servicoId,
        String nomeServico,
        BigDecimal valorUnitario,
        Duration duracao) {}