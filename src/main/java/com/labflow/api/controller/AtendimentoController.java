package com.labflow.api.controller;

import com.labflow.api.dto.AtendimentoDTO;
import com.labflow.api.dto.MapaColetaDTO;
import com.labflow.api.model.Atendimento;
import com.labflow.api.service.AtendimentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atendimentos")
@RequiredArgsConstructor
@Tag(name = "Atendimento", description = "Gestão de ordens de serviço e exames do paciente")
public class AtendimentoController {

    private final AtendimentoService service;

    @PostMapping
    @Operation(summary = "Inicia um novo atendimento para o paciente")
    public ResponseEntity<Atendimento> criar(@Valid @RequestBody AtendimentoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Lista todos os atendimentos (histórico)")
    public ResponseEntity<List<Atendimento>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}/mapa-coleta")
    @Operation(summary = "Gera o mapa de trabalho para o técnico de coleta")
    public ResponseEntity<MapaColetaDTO> obterMapa(@PathVariable Long id) {
        return ResponseEntity.ok(service.gerarMapaColeta(id));
    }
}