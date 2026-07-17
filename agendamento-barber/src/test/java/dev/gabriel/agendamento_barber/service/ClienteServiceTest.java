package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteRequestDto;
import dev.gabriel.agendamento_barber.entity.ClienteEntity;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.mapper.ClienteMapper;
import dev.gabriel.agendamento_barber.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;

    @Mock
    private ClienteMapper mapper;

    @Captor
    private ArgumentCaptor<ClienteEntity> captor;

    @InjectMocks
    private ClienteService service;

    @Test
    public void deveLancarExcessaoCpfDuplicado() {

        ClienteRequestDto clienteNovo = new ClienteRequestDto(
                "Gabriel",
                "123123123",
                "11111111111111"
        );

        when(repository.existsByCpf("11111111111111")).thenReturn(true);

        assertThrows(BusinessException.class, () -> {
            service.cadastrar(clienteNovo);
        });
    }

    @Test
    public void deveCadastrarComSucesso() {

        ClienteRequestDto cliente = new ClienteRequestDto(
                "g",
                "12121212121212",
                "12121212121212"
        );

        when(repository.existsByCpf("12121212121212")).thenReturn(false);
        when(repository.save(any(ClienteEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        service.cadastrar(cliente);

        verify(repository).save(captor.capture());

        ClienteEntity clienteSalvo = captor.getValue();

        assertEquals("g", clienteSalvo.getNome());
        assertEquals("12121212121212", clienteSalvo.getTelefone());
        assertEquals("12121212121212", clienteSalvo.getCpf());
    }
}
