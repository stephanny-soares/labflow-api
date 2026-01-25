package com.labflow.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record AtendimentoDTO(
        @NotNull(message = "O ID do paciente é obrigatório")
        Long pacienteId,

        @NotEmpty(message = "A lista de exames não pode estar vazia")
        List<Long> examesIds
) {}