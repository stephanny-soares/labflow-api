package com.labflow.api.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoAmostra {
    SANGUE("Sangue"),
    URINA("Urina"),
    FEZES("Fezes"),
    SECRECAO("Secreção"),
    SWAB("Swab Estéril"),
    RASPADO("Raspado Cutâneo"),
    SALIVA("Saliva"),
    LIQUIDOS("Líquidos Biológicos");

    private final String descricao;

    TipoAmostra(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }

    @JsonCreator
    public static TipoAmostra fromDescricao(String texto) {
        if (texto == null) return null;

        for (TipoAmostra tipo : TipoAmostra.values()) {
            // Tenta comparar com a descrição (ex: "Sangue")
            // OU com o nome técnico (ex: "SANGUE")
            if (tipo.descricao.equalsIgnoreCase(texto) || tipo.name().equalsIgnoreCase(texto)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de amostra inválido: " + texto);
    }
}