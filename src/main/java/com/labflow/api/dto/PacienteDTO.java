package com.labflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import java.time.LocalDate;

@Data
@Schema(description = "Dados para cadastro ou atualização de paciente")
public class PacienteDTO {

    @Schema(description = "Nome completo do paciente", example = "Joao Marques")
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @Schema(description = "CPF ou Documento de Identificação", example = "99988877766")
    @NotBlank(message = "O identificador (CPF/ID) é obrigatório")
    private String cpfOuId;

    @Schema(description = "Data de nascimento no formato YYYY-MM-DD", example = "1990-05-20")
    @NotNull(message = "A data de nascimento é obrigatória")
    @Past(message = "A data de nascimento deve ser no passado")
    private LocalDate dataNascimento;

    @Schema(description = "Sexo biológico", allowableValues = {"MASCULINO", "FEMININO", "OUTRO"}, example = "MASCULINO")
    @Pattern(regexp = "^(MASCULINO|FEMININO|OUTRO)$", message = "Sexo inválido")
    private String sexo;
}