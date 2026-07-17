package dev.gabriel.agendamento_barber.dto.ProfissionalDto;

import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoResumoDto;

import java.util.List;

public record ProfissionalResponseDto(

        Long id,

        String nome,

        String telefone,

        String cpf,

        String endereco,

        List<ServicoResumoDto> servicos) {}