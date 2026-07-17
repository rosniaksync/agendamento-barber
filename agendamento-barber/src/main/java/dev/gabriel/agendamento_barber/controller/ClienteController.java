package dev.gabriel.agendamento_barber.controller;

import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteRequestDto;
import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteResponseDto;
import dev.gabriel.agendamento_barber.dto.ClienteDto.ClienteUpdateDto;
import dev.gabriel.agendamento_barber.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ClienteResponseDto> cadastrarCliente(@RequestBody @Valid ClienteRequestDto dto, UriComponentsBuilder uriBuilder) {
        ClienteResponseDto cliente = service.cadastrar(dto);
        URI uri = uriBuilder.path("/v1/clientes/{id}").buildAndExpand(cliente.id()).toUri();
        return ResponseEntity.created(uri).body(cliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Page<ClienteResponseDto>> listarTodos(Pageable pageable) {
        Page<ClienteResponseDto> cliente = service.listarTodos(pageable);
        return ResponseEntity.ok(cliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> listarUm(@PathVariable Long id) {
        ClienteResponseDto cliente = service.listarUm(id);
        return ResponseEntity.ok(cliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> atualizarCliente(@PathVariable Long id, @Valid @RequestBody ClienteUpdateDto dto) {
        ClienteResponseDto cliente = service.atualizar(id, dto);
        return ResponseEntity.ok(cliente);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}