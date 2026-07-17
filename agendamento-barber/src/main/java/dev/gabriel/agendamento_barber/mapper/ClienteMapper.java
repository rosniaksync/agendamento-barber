package dev.gabriel.agendamento_barber.mapper;

import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteResponseDto;
import dev.gabriel.agendamento_barber.entity.ClienteEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteResponseDto toResponseDto(ClienteEntity cliente) {
        return new ClienteResponseDto(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getCpf()
        );
    }
}