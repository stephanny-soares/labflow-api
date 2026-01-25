package com.labflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record MaterialColetaDTO(
        @NotBlank(message = "O nome do material é obrigatório")
        String nome,

        @NotBlank(message = "A cor da tampa é obrigatória para identificação visual")
        String corTampa,

        String aditivo,

        @Positive(message = "O volume deve ser um número positivo")
        Double volumeRecomendado,

        boolean ativo
) {}