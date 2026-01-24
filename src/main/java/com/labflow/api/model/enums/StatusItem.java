package com.labflow.api.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusItem {
    PENDENTE("Pendente"),
    COLETADO("Coletado"),
    ERRO("Erro na Coleta");

    private final String descricao;

    StatusItem(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }
}