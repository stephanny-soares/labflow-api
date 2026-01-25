package com.labflow.api.controller;

import com.labflow.api.dto.MaterialColetaDTO;
import com.labflow.api.model.MaterialColeta;
import com.labflow.api.service.MaterialColetaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais-coleta")
@RequiredArgsConstructor
@Tag(name = "Materiais de Coleta", description = "Gerenciamento de tubos e frascos de coleta")
public class MaterialColetaController {

    private final MaterialColetaService service;

    @PostMapping
    @Operation(summary = "Cadastra um novo material (tubo/frasco)")
    public ResponseEntity<MaterialColeta> criar(@Valid @RequestBody MaterialColetaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Lista todos os materiais ativos")
    public ResponseEntity<List<MaterialColeta>> listar() {
        return ResponseEntity.ok(service.listarAtivos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um material pelo ID")
    public ResponseEntity<MaterialColeta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza dados de um material")
    public ResponseEntity<MaterialColeta> atualizar(@PathVariable Long id, @Valid @RequestBody MaterialColetaDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativa um material (Soft Delete)")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}