package com.labflow.api.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoAmostra {
    SANGUE("Sangue"),
    URINA("Urina"),
    FEZES("Fezes"),
    SECRECAO("Secreção"),
    SWAB("Swab Estéril"),
    RASPADO("Raspado Cutâneo"),
    LIQUIDOS("Líquidos Biológicos");

    private final String descricao;

    TipoAmostra(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }

    public static TipoAmostra fromDescricao(String texto) {
        for (TipoAmostra tipo : TipoAmostra.values()) {
            if (tipo.descricao.equalsIgnoreCase(texto)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de amostra inválido: " + texto);
    }
}