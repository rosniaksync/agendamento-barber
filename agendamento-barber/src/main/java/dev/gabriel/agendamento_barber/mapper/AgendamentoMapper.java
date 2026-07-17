package dev.gabriel.agendamento_barber.mapper;

import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoResponseDto;
import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteResumoDto;
import dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto.ItemAgendamentoResponseDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResumoDto;
import dev.gabriel.agendamento_barber.entity.AgendamentoEntity;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoMapper {

    public AgendamentoResponseDto toResponseDto(AgendamentoEntity agendamento) {
        return new AgendamentoResponseDto(
                agendamento.getId(),
                agendamento.getDataHoraInicio(),
                new ClienteResumoDto(
                        agendamento.getCliente().getId(),
                        agendamento.getCliente().getNome()
                ),
                new ProfissionalResumoDto(
                        agendamento.getProfissional().getId(),
                        agendamento.getProfissional().getNome()
                ),
                agendamento.getItens()
                        .stream()
                        .map(item -> new ItemAgendamentoResponseDto(
                                item.getId(),
                                item.getServico().getId(),
                                item.getServico().getNome(),
                                item.getValorUnitario(),
                                item.getDuracao()
                        ))
                        .toList()
        );
    }
}