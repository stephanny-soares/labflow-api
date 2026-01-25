package com.labflow.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.labflow.api.model.enums.StatusItem;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "itens_atendimento")
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemAtendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "atendimento_id", nullable = false)
    private Atendimento atendimento;

    @ManyToOne
    @JoinColumn(name = "exame_id", nullable = false)
    private Exame exame;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_item", nullable = false)
    @Builder.Default
    private StatusItem statusItem = StatusItem.PENDENTE;

    private LocalDateTime dataHoraColeta;

    @Column(columnDefinition = "TEXT")
    private String observacaoTecnica;

    private String resultado;
    private LocalDateTime dataHoraResultado;
}