package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalRequestDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResponseDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalUpdateDto;
import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import dev.gabriel.agendamento_barber.entity.ServicoEntity;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.mapper.ProfissionalMapper;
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
public class ProfissionalService {

    private final ProfissionalRepository profissionalRepository;
    private final ServicoRepository servicoRepository;
    private final ProfissionalMapper mapper;

    public ProfissionalResponseDto cadastrar(ProfissionalRequestDto dto) {

        if(profissionalRepository.existsByCpf(dto.cpf())) {
            throw new BusinessException("Esse cpf já foi cadastrado");
        }

        List<ServicoEntity> servicos = dto.servicoId()
                .stream()
                .map(this::buscarServicoPorId)
                .toList();

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .nome(dto.nome())
                .telefone(dto.telefone())
                .cpf(dto.cpf())
                .endereco(dto.endereco())
                .build();

        servicos.forEach(servico -> servico.getProfissionais().add(profissional));

        ProfissionalEntity profissionalSalvo = profissionalRepository.save(profissional);

        return mapper.toResponseDto(profissionalSalvo);
    }

    public Page<ProfissionalResponseDto> listarTodos(Pageable pageable) {
        return profissionalRepository.findAll(pageable)
                .map(mapper::toResponseDto);
    }

    public ProfissionalResponseDto listarUm(Long id) {
        ProfissionalEntity profissional = buscarProfissionalPorId(id);
        return mapper.toResponseDto(profissional);
    }

    @Transactional
    public ProfissionalResponseDto atualizar(Long id, ProfissionalUpdateDto dto) {
        ProfissionalEntity profissional = buscarProfissionalPorId(id);

        if (dto.nome() != null) {
            profissional.setNome(dto.nome());
        }
        if (dto.telefone() != null) {
            profissional.setTelefone(dto.telefone());
        }
        if (dto.cpf() != null) {
            profissional.setCpf(dto.cpf());
        }
        if (dto.endereco() != null) {
            profissional.setEndereco(dto.endereco());
        }
        if (dto.servicoId() != null) {
            profissional.getServicos().forEach(servico -> servico.getProfissionais().remove(profissional));

            List<ServicoEntity> servicos = dto.servicoId()
                    .stream()
                    .map(this::buscarServicoPorId)
                    .toList();

            servicos.forEach(servico -> servico.getProfissionais().add(profissional));
        }

        return mapper.toResponseDto(profissional);
    }

    public void deletar(Long id) {
        buscarProfissionalPorId(id);
        profissionalRepository.deleteById(id);
    }

    private ServicoEntity buscarServicoPorId(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum serviço com o id: " + id));
    }

    private ProfissionalEntity buscarProfissionalPorId(Long id) {
        return profissionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum profissional com o id: " + id));
    }
}
