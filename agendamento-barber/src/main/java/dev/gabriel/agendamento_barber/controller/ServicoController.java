package dev.gabriel.agendamento_barber.controller;

import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoRequestDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoResponseDto;
import dev.gabriel.agendamento_barber.dto.ServicoDto.ServicoUpdateDto;
import dev.gabriel.agendamento_barber.service.ServicoService;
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
@RequestMapping("/v1/servicos")
@RequiredArgsConstructor
public class ServicoController {

    private final ServicoService service;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ServicoResponseDto> cadastrar(@RequestBody @Valid ServicoRequestDto dto, UriComponentsBuilder uriBuilder) {
        ServicoResponseDto servico = service.cadastrar(dto);
        URI uri = uriBuilder.path("/v1/servicos/{id}").buildAndExpand(servico.id()).toUri();
        return ResponseEntity.created(uri).body(servico);
    }

    @GetMapping
    public ResponseEntity<Page<ServicoResponseDto>> listarTodos(Pageable pageable) {
        Page<ServicoResponseDto> servicos = service.listarTodos(pageable);
        return ResponseEntity.ok(servicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicoResponseDto> listarUm(@PathVariable Long id) {
        ServicoResponseDto servico = service.listarUm(id);
            return ResponseEntity.ok(servico);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ServicoResponseDto> atualizar(@PathVariable Long id, @RequestBody @Valid ServicoUpdateDto dto) {
        ServicoResponseDto servico = service.atualizar(id, dto);
        return ResponseEntity.ok(servico);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
