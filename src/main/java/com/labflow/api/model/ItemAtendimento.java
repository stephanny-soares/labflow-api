package com.labflow.api.model;

import com.labflow.api.model.enums.StatusItem;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "itens_atendimento")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemAtendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "atendimento_id", nullable = false)
    private Atendimento atendimento;

    @ManyToOne
    @JoinColumn(name = "exame_id", nullable = false)
    private Exame exame;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_item", nullable = false)
    private StatusItem statusItem;

    private LocalDateTime dataHoraColeta;

    @Column(columnDefinition = "TEXT")
    private String observacaoTecnica;
}