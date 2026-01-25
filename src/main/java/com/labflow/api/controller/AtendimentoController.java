package com.labflow.api.controller;

import com.labflow.api.dto.AtendimentoDTO;
import com.labflow.api.dto.MapaColetaDTO;
import com.labflow.api.dto.RegistroColetaDTO;
import com.labflow.api.model.Atendimento;
import com.labflow.api.model.ItemAtendimento;
import com.labflow.api.service.AtendimentoService;
import com.labflow.api.service.RelatorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atendimentos")
@RequiredArgsConstructor
@Tag(name = "Atendimento", description = "Gestão de ordens de serviço e exames do paciente")
public class AtendimentoController {

    private final AtendimentoService service;
    private final RelatorioService relatorioService;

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

    @GetMapping("/{id}")
    @Operation(summary = "Busca um atendimento detalhado pelo ID")
    public Atendimento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/{id}/mapa-coleta")
    @Operation(summary = "Gera o mapa de trabalho para o técnico de coleta")
    public ResponseEntity<MapaColetaDTO> obterMapa(@PathVariable Long id) {
        return ResponseEntity.ok(service.gerarMapaColeta(id));
    }

    @GetMapping(value = "/{id}/protocolo", produces = MediaType.APPLICATION_PDF_VALUE)
    @Operation(summary = "Gera o comprovante de atendimento em PDF")
    public ResponseEntity<byte[]> baixarProtocolo(@PathVariable Long id) {
        Atendimento atendimento = service.buscarPorId(id);
        byte[] pdf = relatorioService.gerarProtocoloAtendimento(atendimento);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "inline; filename=protocolo_atendimento_" + id + ".pdf")
                .body(pdf);
    }
    @GetMapping("/{id}/itens-coleta")
    @Operation(summary = "Lista itens do atendimento ordenados por prioridade para a coleta")
    public List<ItemAtendimento> listarItensColeta(@PathVariable Long id) {
        return service.listarItensParaColeta(id);
    }

    @PostMapping("/{id}/coletar")
    @Operation(summary = "Registra a coleta de um ou mais exames e possíveis ocorrências")
    public ResponseEntity<Void> registrarColeta(@PathVariable Long id, @RequestBody RegistroColetaDTO dto) {
        service.registrarColeta(id, dto);
        return ResponseEntity.ok().build();
    }
}