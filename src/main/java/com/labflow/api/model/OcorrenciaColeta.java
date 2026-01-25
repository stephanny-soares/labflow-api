package com.labflow.api.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ocorrencias_coleta")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class OcorrenciaColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_atendimento_id")
    private ItemAtendimento itemAtendimento;

    private String descricao; // Ex: "Amostra insuficiente"
    private String tecnico;
    private LocalDateTime dataHora;
}