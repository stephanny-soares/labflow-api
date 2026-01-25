package com.labflow.api.dto;

import com.labflow.api.model.enums.TipoAmostra;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ExameDTO(
        @NotBlank(message = "O mnemônico é obrigatório")
        String mnemonico,

        @NotBlank(message = "O nome do exame é obrigatório")
        String nome,

        String categoria,

        @NotNull(message = "O tipo de amostra é obrigatório")
        TipoAmostra tipoAmostra,

        String materialColeta,
        Integer prioridadeColeta,
        Integer tempoJejumHoras,
        String instrucaoLeiga,
        String instrucaoTecnica,
        String glossarioClinico,
        String interferentesComuns,
        boolean ativo
) {}