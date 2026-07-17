package dev.gabriel.agendamento_barber.dto.AgendamentoDto;

import dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto.ItemAgendamentoRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

public record AgendamentoRequestDto(
        @NotNull
        LocalDateTime dataHoraInicio,

        @NotNull
        Long clienteId,

        @NotNull
        Long profissionalId,

        @Valid
        List<ItemAgendamentoRequestDto> servicos) {}