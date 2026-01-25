package com.labflow.api.dto;

import java.util.List;
import java.util.Map;

public record MapaColetaDTO(
        Long atendimentoId,
        String pacienteNome,
        Map<String, List<String>> materiaisNecessarios // Chave: Nome do Tubo, Valor: Lista de Exames
) {}