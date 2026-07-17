package dev.gabriel.agendamento_barber.dto.UsuarioDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequestDto(

        @Email
        @NotBlank(message = "O email esta incorreto")
        String email,

        @Size(min = 8)
        @NotBlank(message = "A senha esta incorreta")
        String senha) {}