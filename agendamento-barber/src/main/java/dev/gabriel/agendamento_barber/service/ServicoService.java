package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoRequestDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoResponseDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoUpdateDto;
import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import dev.gabriel.agendamento_barber.entity.ServicoEntity;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.mapper.ServicoMapper;
import dev.gabriel.agendamento_barber.repository.ProfissionalRepository;
import dev.gabriel.agendamento_barber.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository repository;
    private final ProfissionalRepository profissionalRepository;
    private final ServicoMapper mapper;

    public ServicoResponseDto cadastrar(ServicoRequestDto dto) {
        if (repository.existsByNome(dto.nome())) {
            throw new BusinessException("Já existe um serviço cadastrado com esse nome");
        }

        List<ProfissionalEntity> profissionais = dto.profissionaisIds()
                .stream()
                .map(this::buscarProfissionalPorId)
                .toList();

        ServicoEntity servico = ServicoEntity.builder()
                .nome(dto.nome())
                .preco(dto.preco())
                .tempoDoServico(dto.tempoDoServico())
                .profissionais(profissionais)
                .build();

        ServicoEntity servicoSalvo = repository.save(servico);

        return mapper.toResponseDto(servicoSalvo);
    }

    public Page<ServicoResponseDto> listarTodos(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponseDto);
    }

    public ServicoResponseDto listarUm(Long id) {
        ServicoEntity servico = buscarServicoPorId(id);
        return mapper.toResponseDto(servico);
    }

    @Transactional
    public ServicoResponseDto atualizar(Long id, ServicoUpdateDto dto) {
        ServicoEntity servico = buscarServicoPorId(id);

        if (dto.nome() != null) {
            servico.setNome(dto.nome());
        }
        if (dto.preco() != null) {
            servico.setPreco(dto.preco());
        }
        if (dto.tempoDoServico() != null) {
            servico.setTempoDoServico(dto.tempoDoServico());
        }
        if (dto.profissionaisIds() != null) {
            List<ProfissionalEntity> profissionais = dto.profissionaisIds()
                    .stream()
                    .map(this::buscarProfissionalPorId)
                    .toList();

            servico.setProfissionais(profissionais);
        }

        return mapper.toResponseDto(servico);
    }

    public void deletar(Long id) {
        buscarServicoPorId(id);
        repository.deleteById(id);
    }

    private ProfissionalEntity buscarProfissionalPorId(Long id) {
        return profissionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum profissional com o id: " + id));
    }

    private ServicoEntity buscarServicoPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum serviço com o id: " + id));
    }
}