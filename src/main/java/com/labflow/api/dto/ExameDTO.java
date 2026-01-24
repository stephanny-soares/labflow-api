package com.labflow.api.dto;

import com.labflow.api.model.enums.TipoAmostra;

public record ExameDTO(
        String mnemonico,
        String nome,
        String categoria,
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