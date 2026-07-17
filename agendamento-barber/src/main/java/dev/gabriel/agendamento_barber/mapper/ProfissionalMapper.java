package dev.gabriel.agendamento_barber.mapper;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResponseDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoResumoDto;
import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProfissionalMapper {

    public ProfissionalResponseDto toResponseDto(ProfissionalEntity profissional) {

        List<ServicoResumoDto> servicosResumo = profissional.getServicos() == null
                ? List.of()
                : profissional.getServicos().stream()
                .map(servico -> new ServicoResumoDto(servico.getId(), servico.getNome()))
                .toList();

        return new ProfissionalResponseDto(
        profissional.getId(),
        profissional.getNome(),
        profissional.getTelefone(),
        profissional.getCpf(),
        profissional.getEndereco(),
        servicosResumo
        );
    }
}