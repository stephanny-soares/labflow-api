package com.labflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "Dados para abertura de um novo atendimento")
public record AtendimentoDTO(
        @Schema(description = "ID único do paciente já cadastrado", example = "1")
        @NotNull(message = "O ID do paciente é obrigatório")
        Long pacienteId,

        @Schema(description = "Lista de IDs dos exames", example = "[40, 42]")
        List<Long> examesIds,

        @Schema(description = "Lista de Mnemônicos dos exames", example = "[\"HEMO\", \"GLI\"]")
        List<String> mnemonicos,

        @Schema(description = "Confirmação de entrega de instruções ao paciente", example = "true")
        boolean orientacaoEntregue
) {}