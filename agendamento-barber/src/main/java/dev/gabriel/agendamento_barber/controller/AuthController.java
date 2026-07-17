package dev.gabriel.agendamento_barber.controller;

import dev.gabriel.agendamento_barber.dto.UsuarioDto.LoginRequestDto;
import dev.gabriel.agendamento_barber.dto.UsuarioDto.RegistroRequestDto;
import dev.gabriel.agendamento_barber.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/registrar")
    public ResponseEntity<Void> registrarCliente(@Valid @RequestBody RegistroRequestDto dto) {
        service.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginCliente(@Valid @RequestBody LoginRequestDto dto) {
        String token = service.login(dto);
        return ResponseEntity.ok(token);
    }
}