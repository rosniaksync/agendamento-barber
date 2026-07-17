package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteRequestDto;
import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteResponseDto;
import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteUpdateDto;
import dev.gabriel.agendamento_barber.entity.ClienteEntity;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.mapper.ClienteMapper;
import dev.gabriel.agendamento_barber.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public ClienteResponseDto cadastrar(ClienteRequestDto dto) {
        if(repository.existsByCpf(dto.cpf())) {
            throw new BusinessException("Esse cpf já foi cadastrado");
        }

        ClienteEntity cliente = ClienteEntity.builder()
                .nome(dto.nome())
                .telefone(dto.telefone())
                .cpf(dto.cpf())
                .build();

        ClienteEntity clienteSalvo = repository.save(cliente);

        return mapper.toResponseDto(clienteSalvo);
    }

    public Page<ClienteResponseDto> listarTodos(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponseDto);
    }

    public ClienteResponseDto listarUm(Long id) {
        ClienteEntity cliente = buscarClientePorId(id);
        return mapper.toResponseDto(cliente);
    }

    @Transactional
    public ClienteResponseDto atualizar(Long id, ClienteUpdateDto dto) {
        ClienteEntity cliente = buscarClientePorId(id);

        if (dto.nome() != null) {
            cliente.setNome(dto.nome());
        }
        if (dto.telefone() != null) {
            cliente.setTelefone(dto.telefone());
        }
        if (dto.cpf() != null) {
            cliente.setCpf(dto.cpf());
        }

        return mapper.toResponseDto(cliente);
    }

    public void deletar(Long id) {
        buscarClientePorId(id);
        repository.deleteById(id);
    }

    private ClienteEntity buscarClientePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum cliente com o id: " + id));
    }
}