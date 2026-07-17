package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalUpdateDto;
import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import dev.gabriel.agendamento_barber.entity.ServicoEntity;
import dev.gabriel.agendamento_barber.mapper.ProfissionalMapper;
import dev.gabriel.agendamento_barber.repository.ProfissionalRepository;
import dev.gabriel.agendamento_barber.repository.ServicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProfissionalServiceTest {

    @Mock
    private ProfissionalRepository repository;

    @Mock
    private ServicoRepository servicoRepository;

    @Mock
    private ProfissionalMapper mapper;

    @InjectMocks
    private ProfissionalService service;

    @Test
    public void deveAtualizarServicoDeProfissional() {

        ProfissionalEntity profissional = ProfissionalEntity.builder()
                .id(1L)
                .nome("Julia")
                .build();

        ServicoEntity servico = ServicoEntity.builder()
                .id(1L)
                .nome("Barba")
                .profissionais(new ArrayList<>(List.of(profissional)))
                .build();

        profissional.setServicos(new ArrayList<>(List.of(servico)));

        ServicoEntity servicoNovo = ServicoEntity.builder()
                .id(2L)
                .nome("Cabelo")
                .build();

        ProfissionalUpdateDto profissionalNovo = new ProfissionalUpdateDto(
                "Varua",
                "12121212121212",
                "12121212121212",
                "123",
                List.of(2L)
        );

        when(repository.findById(1L)).thenReturn(Optional.of(profissional));
        when(servicoRepository.findById(2L)).thenReturn(Optional.of(servicoNovo));

        service.atualizar(1L, profissionalNovo);

        assertFalse(servico.getProfissionais().contains(profissional));
        assertTrue(servicoNovo.getProfissionais().contains(profissional));
    }
}
