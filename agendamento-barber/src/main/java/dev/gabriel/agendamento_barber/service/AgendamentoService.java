package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.config.RabbitMQConfig;
import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoCriadoEventDto;
import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoRequestDto;
import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoResponseDto;
import dev.gabriel.agendamento_barber.entity.*;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.mapper.AgendamentoMapper;
import dev.gabriel.agendamento_barber.repository.AgendamentoRepository;
import dev.gabriel.agendamento_barber.repository.ClienteRepository;
import dev.gabriel.agendamento_barber.repository.ProfissionalRepository;
import dev.gabriel.agendamento_barber.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final ProfissionalRepository profissionalRepository;
    private final ServicoRepository servicoRepository;
    private final AgendamentoMapper agendamentoMapper;
    private final RabbitTemplate rabbitTemplate;

    public AgendamentoResponseDto cadastrar(AgendamentoRequestDto dto) {
        ClienteEntity cliente = buscarClientePorId(dto.clienteId());

        ProfissionalEntity profissional = buscarProfissionalPorId(dto.profissionalId());

        AgendamentoEntity agendamento = AgendamentoEntity.builder()
                .cliente(cliente)
                .profissional(profissional)
                .dataHoraInicio(dto.dataHoraInicio())
                .build();

        List<ItemAgendamentoEntity> itens = dto.servicos()
                .stream()
                .map(itemDto -> {
                    ServicoEntity servico = buscarServicoPorId(itemDto.servicoId());

                    return ItemAgendamentoEntity.builder()
                            .agendamento(agendamento)
                            .servico(servico)
                            .valorUnitario(servico.getPreco())
                            .duracao(servico.getTempoDoServico())
                            .build();
                }).toList();

        Duration tempoTotal = itens.stream()
                .map(ItemAgendamentoEntity::getDuracao)
                .reduce(Duration.ZERO, Duration::plus);

        LocalDateTime inicioNovo = dto.dataHoraInicio();
        LocalDateTime fimNovo = inicioNovo.plus(tempoTotal);

        List<AgendamentoEntity> agendamentoDoProfissional =
                agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(
                        profissional,
                        inicioNovo.toLocalDate().atStartOfDay(),
                        fimNovo.toLocalDate().atTime(23, 59, 59));

        boolean existeConflito = agendamentoDoProfissional.stream()
                .anyMatch(agendamentoExistente -> {
                    LocalDateTime inicioExistente = agendamentoExistente.getDataHoraInicio();

                    Duration duracaoExistente = agendamentoExistente.getItens()
                            .stream()
                            .map(ItemAgendamentoEntity::getDuracao)
                            .reduce(Duration.ZERO, Duration::plus);

                    LocalDateTime fimExistente = inicioExistente.plus(duracaoExistente);

                    return inicioNovo.isBefore(fimExistente)
                            && fimNovo.isAfter(inicioExistente);
                });

        if (existeConflito) {
            throw new BusinessException("Já existe um agendamnto para esse profissional neste horário");
        }

        agendamento.setItens(itens);

        AgendamentoEntity agendamentoSalvo = agendamentoRepository.save(agendamento);

        List<String> nomesServicos = itens.stream()
                        .map(item -> item.getServico().getNome())
                        .toList();

        AgendamentoCriadoEventDto event = new AgendamentoCriadoEventDto(
                cliente.getNome(),
                profissional.getNome(),
                agendamentoSalvo.getDataHoraInicio(),
                nomesServicos
        );

        rabbitTemplate.convertAndSend(RabbitMQConfig.FILA_AGENDAMENTO_CRIADO, event);

        return agendamentoMapper.toResponseDto(agendamentoSalvo);
    }

    public Page<AgendamentoResponseDto> listarPorData(LocalDate data, Pageable pageable) {
        LocalDateTime inicioDoDia = data.atStartOfDay();
        LocalDateTime fimDoDia = data.atTime(23, 59, 59);

        Page<AgendamentoEntity> agendamentos =
                agendamentoRepository.findByDataHoraInicioBetween(
                inicioDoDia,
                fimDoDia,
                pageable
                );

        return agendamentos.map(agendamentoMapper::toResponseDto);
    }

    public Page<AgendamentoResponseDto> listarPorProfissional(Pageable pageable, Long profissionalId) {
        ProfissionalEntity profissional = buscarProfissionalPorId(profissionalId);

        Page<AgendamentoEntity> agendamentos =
                agendamentoRepository.findByProfissional(profissional, pageable);

        return agendamentos.map(agendamentoMapper::toResponseDto);
    }

    public AgendamentoResponseDto atualizar(Long id, AgendamentoRequestDto dto) {
        AgendamentoEntity agendamento = buscarAgendamentoPorId(id);

        ClienteEntity cliente = buscarClientePorId(dto.clienteId());

        ProfissionalEntity profissional = buscarProfissionalPorId(dto.profissionalId());

        List<ItemAgendamentoEntity> itens = dto.servicos()
                .stream()
                .map(itemDto -> {
                    ServicoEntity servico = buscarServicoPorId(itemDto.servicoId());

                    return ItemAgendamentoEntity.builder()
                            .agendamento(agendamento)
                            .servico(servico)
                            .valorUnitario(servico.getPreco())
                            .duracao(servico.getTempoDoServico())
                            .build();
                }).toList();

        Duration tempoTotal = itens.stream()
                .map(ItemAgendamentoEntity::getDuracao)
                .reduce(Duration.ZERO, Duration::plus);

        LocalDateTime inicioNovo = dto.dataHoraInicio();
        LocalDateTime fimNovo = inicioNovo.plus(tempoTotal);

        List<AgendamentoEntity> agendamentosDoProfissional =
                agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(
                        profissional,
                        inicioNovo.toLocalDate().atStartOfDay(),
                        fimNovo.toLocalDate().atTime(23, 59, 59)
                );

        boolean existeConflito = agendamentosDoProfissional.stream()
                .filter(agendamentoExistente -> !agendamentoExistente.getId().equals(id))
                .anyMatch(agendamentoExistente -> {
                    LocalDateTime inicioExistente = agendamentoExistente.getDataHoraInicio();

                    Duration duracaoExistente = agendamentoExistente.getItens()
                            .stream()
                            .map(ItemAgendamentoEntity::getDuracao)
                            .reduce(Duration.ZERO, Duration::plus);

                    LocalDateTime fimExistente = inicioExistente.plus(duracaoExistente);

                    return inicioNovo.isBefore(fimExistente)
                            && fimNovo.isAfter(inicioExistente);
                });

        if(existeConflito) {
            throw new BusinessException("Já existe um agendamento com esse profissional nesse horário");
        }

        agendamento.setCliente(cliente);
        agendamento.setProfissional(profissional);
        agendamento.setDataHoraInicio(inicioNovo);
        agendamento.setItens(itens);

        AgendamentoEntity agendamentoSalvo = agendamentoRepository.save(agendamento);

        return agendamentoMapper.toResponseDto(agendamentoSalvo);
    }

    public void deletar(Long id) {
        buscarAgendamentoPorId(id);
        agendamentoRepository.deleteById(id);
    }

    private ClienteEntity buscarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum cliente com o id: " + id));
    }

    private ProfissionalEntity buscarProfissionalPorId(Long id) {
        return profissionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum profissional com o id: " + id));
    }

    private ServicoEntity buscarServicoPorId(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum serviço com o id: " + id));
    }

    private AgendamentoEntity buscarAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum agendamento com o id: " + id));
    }
}