package dev.gabriel.agendamento_barber.dto.AgendamentoDto;

import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteResumoDto;
import dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto.ItemAgendamentoResponseDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResumoDto;

import java.time.LocalDateTime;
import java.util.List;

public record AgendamentoResponseDto(
        Long id,
        LocalDateTime dataHoraInicio,
        ClienteResumoDto cliente,
        ProfissionalResumoDto profissional,
        List<ItemAgendamentoResponseDto> itens) {}