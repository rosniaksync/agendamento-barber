package dev.gabriel.agendamento_barber.dto.ClienteDto;

public record ClienteResponseDto(

        Long id,
        String nome,
        String telefone,
        String cpf) {}