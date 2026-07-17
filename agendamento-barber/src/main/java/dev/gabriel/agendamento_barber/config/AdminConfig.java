package dev.gabriel.agendamento_barber.config;

import dev.gabriel.agendamento_barber.entity.UsuarioEntity;
import dev.gabriel.agendamento_barber.entity.enums.Role;
import dev.gabriel.agendamento_barber.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminConfig implements CommandLineRunner {

        private final UsuarioRepository usuarioRepository;
        private final PasswordEncoder passwordEncoder;

        @Override
        public void run(String... args) {
            if (!usuarioRepository.existsByEmail("admin@barber.com")) {
                UsuarioEntity admin = UsuarioEntity.builder()
                        .email("admin@barber.com")
                        .senha(passwordEncoder.encode("admin123"))
                        .role(Role.ROLE_ADMIN)
                        .ativo(true)
                        .build();

                usuarioRepository.save(admin);
            }
        }
    }