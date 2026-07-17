package dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto;

import jakarta.validation.constraints.NotNull;

public record ItemAgendamentoRequestDto(

        @NotNull
        Long servicoId) {}