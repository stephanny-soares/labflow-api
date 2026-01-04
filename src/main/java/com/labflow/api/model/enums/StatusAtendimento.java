package com.labflow.api.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusAtendimento {
    AGENDADO("Agendado"),
    EM_COLETA("Em Coleta"),
    FINALIZADO("Finalizado"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusAtendimento(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }

    public static StatusAtendimento fromDescricao(String texto) {
        for (StatusAtendimento status : StatusAtendimento.values()) {
            if (status.descricao.equalsIgnoreCase(texto)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de atendimento inválido: " + texto);
    }
}