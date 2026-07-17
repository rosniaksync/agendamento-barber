package dev.gabriel.agendamento_barber.mapper;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResumoDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoResponseDto;
import dev.gabriel.agendamento_barber.entity.ServicoEntity;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {

    public ServicoResponseDto toResponseDto(ServicoEntity servico) {
        return new ServicoResponseDto(
                servico.getId(),
                servico.getNome(),
                servico.getPreco(),
                servico.getTempoDoServico(),
                servico.getProfissionais()
                        .stream()
                        .map(profissional -> new ProfissionalResumoDto(
                                profissional.getId(),
                                profissional.getNome()
                        )).toList()
        );
    }
}
