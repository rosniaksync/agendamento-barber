package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoRequestDto;
import dev.gabriel.agendamento_barber.dto.ItemAgendamentoDto.ItemAgendamentoRequestDto;
import dev.gabriel.agendamento_barber.entity.*;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.mapper.AgendamentoMapper;
import dev.gabriel.agendamento_barber.repository.AgendamentoRepository;
import dev.gabriel.agendamento_barber.repository.ClienteRepository;
import dev.gabriel.agendamento_barber.repository.ProfissionalRepository;
import dev.gabriel.agendamento_barber.repository.ServicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AgendamentoServiceTest {

    @Mock
    private AgendamentoRepository agendamentoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ProfissionalRepository profissionalRepository;

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private AgendamentoMapper agendamentoMapper;

    @Captor
    private ArgumentCaptor<AgendamentoEntity> captor;

    @InjectMocks
    private AgendamentoService agendamentoService;

    @Test
    public void deveCadastrarAgendamentoSemConflito() {

        ClienteEntity cliente = ClienteEntity.builder()
                .id(1L)
                .nome("Gabriel")
                .build();

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .id(1L)
                .nome("Julia")
                .build();

        ServicoEntity servico = ServicoEntity.builder()
                .id(1L)
                .nome("Corte")
                .preco(new BigDecimal("60.00"))
                .tempoDoServico(Duration.ofMinutes(40))
                .build();

        AgendamentoRequestDto agendamentoDto = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 8, 12, 14, 30),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(1L)).thenReturn(Optional.of(servico));
        when(agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(any(), any(), any()))
                .thenReturn(List.of());
        when(agendamentoRepository.save(any(AgendamentoEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        agendamentoService.cadastrar(agendamentoDto);

        verify(agendamentoRepository).save(captor.capture());

        AgendamentoEntity agendamentoSalvo = captor.getValue();

        assertEquals(cliente, agendamentoSalvo.getCliente());
        assertEquals(profissional, agendamentoSalvo.getProfissional());
        assertEquals(LocalDateTime.of(2026, 8, 12, 14, 30),
                agendamentoSalvo.getDataHoraInicio());

        assertEquals(1, agendamentoSalvo.getItens().size());

        assertEquals(servico,
                agendamentoSalvo.getItens().get(0).getServico());

    }

    @Test
    public void naoDeveCadastrarAgendamentoComConflito() {

        ClienteEntity cliente = ClienteEntity.builder()
                .id(1L)
                .nome("Julinha")
                .build();

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .id(1L)
                .nome("Gabriel")
                .build();

        ServicoEntity servico = ServicoEntity.builder()
                .id(1L)
                .nome("Barba")
                .tempoDoServico(Duration.ofMinutes(20))
                .build();

        AgendamentoRequestDto agendamento = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 10, 10, 12, 0),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        AgendamentoEntity agendamentoExistente = AgendamentoEntity.builder()
                .cliente(cliente)
                .profissional(profissional)
                .dataHoraInicio(LocalDateTime.of(2026, 10, 10, 12, 10))
                .build();

        ItemAgendamentoEntity itemExistente = ItemAgendamentoEntity.builder()
                        .agendamento(agendamentoExistente)
                        .servico(servico)
                        .duracao(servico.getTempoDoServico())
                        .build();

        agendamentoExistente.setItens(List.of(itemExistente));

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(1L)).thenReturn(Optional.of(servico));
        when(agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(
                eq(profissional),
                any(LocalDateTime.class),
                any(LocalDateTime.class)
        )).thenReturn(List.of(agendamentoExistente));

        assertThrows(BusinessException.class, () -> {
            agendamentoService.cadastrar(agendamento);
        } );

        verify(agendamentoRepository, never()).save(any());
    }

    @Test
    public void deveAtualizarSemConflito() {

        ClienteEntity cliente = ClienteEntity.builder()
                .id(1L)
                .nome("Julinha")
                .build();

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .id(1L)
                .nome("Gabriel")
                .build();

        ServicoEntity servico = ServicoEntity.builder()
                .id(1L)
                .nome("Barba")
                .tempoDoServico(Duration.ofMinutes(20))
                .build();

        AgendamentoEntity agendamentoExistente = AgendamentoEntity.builder()
                .cliente(cliente)
                .profissional(profissional)
                .dataHoraInicio(LocalDateTime.of(2026, 8, 10, 12, 0))
                .build();

        AgendamentoRequestDto dto =  new AgendamentoRequestDto(
                LocalDateTime.of(2026, 10, 10, 10, 0),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamentoExistente));
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(1L)).thenReturn(Optional.of(servico));
        when(agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(any(), any(), any()))
                .thenReturn(List.of());
        when(agendamentoRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        agendamentoService.atualizar(1L, dto);

        verify(agendamentoRepository).save(captor.capture());

        AgendamentoEntity atualizado =  captor.getValue();

        assertEquals(LocalDateTime.of(2026, 10, 10, 10, 0),
                atualizado.getDataHoraInicio());

        assertEquals(cliente, atualizado.getCliente());
        assertEquals(profissional, atualizado.getProfissional());
        assertEquals(1, atualizado.getItens().size());
        assertEquals(servico, atualizado.getItens().get(0).getServico());
    }

    @Test
    public void naoDeveAtualizarComConflito() {

        ClienteEntity cliente = ClienteEntity.builder()
                .id(1L)
                .nome("Julinha")
                .build();

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .id(1L)
                .nome("Gabriel")
                .build();

        ServicoEntity servico = ServicoEntity.builder()
                .id(1L)
                .nome("Barba")
                .tempoDoServico(Duration.ofMinutes(20))
                .build();

        AgendamentoEntity agendamentoSendoAtualizado = AgendamentoEntity.builder()
                .id(1L)
                .cliente(cliente)
                .profissional(profissional)
                .dataHoraInicio(LocalDateTime.of(2026, 8, 10, 10, 0))
                .build();

        AgendamentoEntity outroAgendamentoConflitante = AgendamentoEntity.builder()
                .id(2L)
                .cliente(cliente)
                .profissional(profissional)
                .dataHoraInicio(LocalDateTime.of(2026, 8, 10, 12, 0))
                .build();

        ItemAgendamentoEntity itemConflitante = ItemAgendamentoEntity.builder()
                .servico(servico)
                .duracao(Duration.ofMinutes(20))
                .build();

        outroAgendamentoConflitante.setItens(List.of(itemConflitante));

        AgendamentoRequestDto dto = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 8, 10, 12, 0),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamentoSendoAtualizado));
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(1L)).thenReturn(Optional.of(servico));
        when(agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(
                eq(profissional),
                any(LocalDateTime.class),
                any(LocalDateTime.class)
        )).thenReturn(List.of(outroAgendamentoConflitante));

        BusinessException ex = assertThrows(BusinessException.class, () -> {
            agendamentoService.atualizar(1L, dto);
        });

        assertEquals("Já existe um agendamento com esse profissional nesse horário", ex.getMessage());

        verify(agendamentoRepository, never()).save(any());
    }

    @Test
    public void deveAtualizarSemConflitarConsigoMesmo() {

        ClienteEntity clienteExistente = ClienteEntity.builder().id(1L).nome("Gabriel").build();
        ProfissionalEntity profissional = ProfissionalEntity.builder().id(1L).nome("Gabriel").build();
        ServicoEntity servico = ServicoEntity.builder()
                .id(1L).nome("Barba").tempoDoServico(Duration.ofMinutes(20)).build();

        AgendamentoEntity agendamento = AgendamentoEntity.builder()
                .id(1L)
                .cliente(clienteExistente)
                .profissional(profissional)
                .dataHoraInicio(LocalDateTime.of(2026, 8, 10, 10, 0))
                .build();

        ItemAgendamentoEntity itens = ItemAgendamentoEntity.builder()
                .servico(servico)
                .duracao(Duration.ofMinutes(20))
                .build();

        agendamento.setItens(List.of(itens));

        AgendamentoRequestDto dto = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 8, 10, 10, 0),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamento));
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteExistente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(1L)).thenReturn(Optional.of(servico));
        when(agendamentoRepository.findByProfissionalAndDataHoraInicioBetween(
                eq(profissional), any(LocalDateTime.class), any(LocalDateTime.class)
        )).thenReturn(List.of(agendamento));
        when(agendamentoRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> agendamentoService.atualizar(1L, dto));

        verify(agendamentoRepository).save(any());
    }

    @Test
    public void clienteNaoEncontrado() {

        AgendamentoRequestDto dto = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 10, 10, 10, 10),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(clienteRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            agendamentoService.cadastrar(dto);
        });
    }

    @Test
    public void profissionalNaoEncontrado() {

        ClienteEntity cliente = ClienteEntity.builder().id(1L).nome("Gabriel").build();

        AgendamentoRequestDto dto = new AgendamentoRequestDto(
                LocalDateTime.of(2026, 10, 10, 10, 10),
                1L,
                1L,
                List.of(new ItemAgendamentoRequestDto(1L))
        );

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(profissionalRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            agendamentoService.cadastrar(dto);
        });
    }

    @Test
    public void deveDeletarAgendamento() {

        AgendamentoEntity agendamento = AgendamentoEntity.builder()
                .id(1L)
                .build();

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.of(agendamento));

        agendamentoService.deletar(1L);

        verify(agendamentoRepository).deleteById(1L);
    }

    @Test
    public void deveLancarExcessaoAoDeletarAgendamentoInexistente() {

        when(agendamentoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            agendamentoService.deletar(1L);
        });

        verify(agendamentoRepository, never()).deleteById(any());
    }
}