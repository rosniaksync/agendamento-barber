package dev.gabriel.agendamento_barber.exception;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public record ErroResponseDto(
        int status,
        String mensagem,
        LocalDateTime timestamp) {}