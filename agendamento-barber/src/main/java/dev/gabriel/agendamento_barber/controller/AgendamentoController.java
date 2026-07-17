package dev.gabriel.agendamento_barber.controller;

import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoRequestDto;
import dev.gabriel.agendamento_barber.dto.AgendamentoDto.AgendamentoResponseDto;
import dev.gabriel.agendamento_barber.service.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.time.LocalDate;

@RestController
@RequestMapping("/v1/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService service;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDto> cadastrarAgendamento(@RequestBody @Valid AgendamentoRequestDto dto, UriComponentsBuilder uriBuilder) {
        AgendamentoResponseDto agendamento = service.cadastrar(dto);
        URI uri = uriBuilder.path("/v1/agendamentos/{id}").buildAndExpand(agendamento.id()).toUri();
        return ResponseEntity.created(uri).body(agendamento);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Page<AgendamentoResponseDto>> listarPorData(@RequestParam LocalDate data, Pageable pageable) {
        Page<AgendamentoResponseDto> agendamento = service.listarPorData(data, pageable);
        return ResponseEntity.ok(agendamento);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/profissional/{profissionalId}")
    public ResponseEntity<Page<AgendamentoResponseDto>> listarPorProfissional(Pageable pageable, @PathVariable Long profissionalId) {
        Page<AgendamentoResponseDto> agendamento = service.listarPorProfissional(pageable, profissionalId);
        return ResponseEntity.ok(agendamento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgendamentoResponseDto> atualizarAgendamento(@PathVariable Long id, @RequestBody @Valid AgendamentoRequestDto dto) {
        AgendamentoResponseDto agendamento = service.atualizar(id, dto);
        return ResponseEntity.ok(agendamento);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAgendamento(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
     }
}