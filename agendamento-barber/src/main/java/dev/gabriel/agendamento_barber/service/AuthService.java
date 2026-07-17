package dev.gabriel.agendamento_barber.service;

import dev.gabriel.agendamento_barber.config.TokenProvider;
import dev.gabriel.agendamento_barber.dto.UsuarioDto.LoginRequestDto;
import dev.gabriel.agendamento_barber.dto.UsuarioDto.RegistroRequestDto;
import dev.gabriel.agendamento_barber.entity.ClienteEntity;
import dev.gabriel.agendamento_barber.entity.UsuarioEntity;
import dev.gabriel.agendamento_barber.entity.enums.Role;
import dev.gabriel.agendamento_barber.exception.BusinessException;
import dev.gabriel.agendamento_barber.exception.ResourceNotFoundException;
import dev.gabriel.agendamento_barber.repository.ClienteRepository;
import dev.gabriel.agendamento_barber.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    public void registrar(RegistroRequestDto dto) {

        ClienteEntity cliente;

        if(clienteRepository.existsByCpf(dto.cpf())) {
            cliente = clienteRepository.findByCpf(dto.cpf())
                    .orElseThrow(() -> new BusinessException("Nenhum cliente cadastrado com esse cpf"));

        } else {
            cliente = ClienteEntity
                    .builder()
                    .nome(dto.nome())
                    .telefone(dto.telefone())
                    .cpf(dto.cpf())
                    .build();
        }

        UsuarioEntity usuario;

        if(usuarioRepository.existsByEmail(dto.email())) {
                    throw new BusinessException("Ja existe um usuario com esse email");
        }

            usuario = UsuarioEntity.builder()
                    .email(dto.email())
                    .senha(passwordEncoder.encode(dto.senha()))
                    .role(Role.ROLE_CLIENTE)
                    .ativo(true)
                    .build();

        UsuarioEntity usuarioSalvo = usuarioRepository.save(usuario);

        cliente.setUsuario(usuarioSalvo);

        clienteRepository.save(cliente);
    }

    public String login(LoginRequestDto dto) {
        UsuarioEntity usuario = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(() -> new BusinessException("E-mail ou senha inválidos"));

        if(!passwordEncoder.matches(dto.senha(), usuario.getSenha())) {
            throw new BusinessException("E-mail ou senha inválidos");
        }

        return tokenProvider.gerarToken(usuario);
    }

    private ClienteEntity buscarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum cliente com o id: " + id));
    }
}