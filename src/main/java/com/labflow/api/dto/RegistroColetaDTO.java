package com.labflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "Dados para registro da coleta de amostras")
public record RegistroColetaDTO(
        @Schema(description = "Lista de IDs dos itens (exames) que foram coletados", example = "[1, 2]")
        @NotEmpty(message = "É necessário informar ao menos um item coletado")
        List<Long> itensIds,

        @Schema(description = "Nome ou login do técnico que realizou a coleta", example = "nomeResponsavel.biomed")
        @NotNull(message = "O técnico responsável deve ser informado")
        String tecnicoResponsavel,

        @Schema(description = "Registro de intercorrências durante a coleta", example = "Paciente apresentou tontura / Amostra com difícil acesso")
        String ocorrencia
) {}