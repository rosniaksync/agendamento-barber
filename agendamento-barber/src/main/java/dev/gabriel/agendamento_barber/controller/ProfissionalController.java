package dev.gabriel.agendamento_barber.controller;

import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalRequestDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalResponseDto;
import dev.gabriel.agendamento_barber.dto.ProfissionalDto.ProfissionalUpdateDto;
import dev.gabriel.agendamento_barber.service.ProfissionalService;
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
@RequestMapping("/v1/profissionais")
@RequiredArgsConstructor
public class ProfissionalController {

    private final ProfissionalService service;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProfissionalResponseDto> cadastrar(@RequestBody @Valid ProfissionalRequestDto dto, UriComponentsBuilder uriBuilder) {
        ProfissionalResponseDto profissional = service.cadastrar(dto);
        URI uri = uriBuilder.path("/v1/profissionais/{id}").buildAndExpand(profissional.id()).toUri();
        return ResponseEntity.created(uri).body(profissional);
    }

    @GetMapping
    public ResponseEntity<Page<ProfissionalResponseDto>> listarTodos(Pageable pageable) {
        Page<ProfissionalResponseDto> profissionais = service.listarTodos(pageable);
        return ResponseEntity.ok(profissionais);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDto> listarUm(@PathVariable Long id) {
        ProfissionalResponseDto profissional = service.listarUm(id);
        return ResponseEntity.ok(profissional);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDto> atualizarProfissional(@PathVariable Long id, @RequestBody @Valid ProfissionalUpdateDto dto) {
        ProfissionalResponseDto profissional = service.atualizar(id, dto);
        return ResponseEntity.ok(profissional);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfissional(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
