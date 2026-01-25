package com.labflow.api.controller;

import com.labflow.api.dto.ExameDTO;
import com.labflow.api.model.Exame;
import com.labflow.api.service.ExameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exames")
@RequiredArgsConstructor
@Tag(name = "Exames", description = "Catálogo técnico de exames laboratoriais")
public class ExameController {

    private final ExameService exameService;

    @PostMapping
    @Operation(summary = "Cadastra um novo exame no catálogo")
    public ResponseEntity<Exame> criar(@Valid @RequestBody ExameDTO dto) {
        Exame novoExame = exameService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoExame);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulta detalhes técnicos de um exame")
    public ResponseEntity<Exame> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(exameService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Lista todos os exames ativos", description = "Retorna o catálogo completo de exames disponíveis no laboratório")
    public ResponseEntity<List<Exame>> listar() {
        return ResponseEntity.ok(exameService.listar());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza informações de um exame existente")
    public ResponseEntity<Exame> atualizar(@PathVariable Long id, @Valid @RequestBody ExameDTO dto) {
        return ResponseEntity.ok(exameService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativa um exame (Soft Delete)")
    public void deletar(@PathVariable Long id) {
        exameService.deletar(id);
    }
}