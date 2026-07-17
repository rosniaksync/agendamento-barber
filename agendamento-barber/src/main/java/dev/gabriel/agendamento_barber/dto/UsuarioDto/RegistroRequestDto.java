package dev.gabriel.agendamento_barber.dto.UsuarioDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequestDto(

        @NotBlank
        String nome,

        @NotBlank
        String telefone,

        @NotBlank
        @Size(min = 14, max = 14)
        String cpf,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 8)
        String senha) {}