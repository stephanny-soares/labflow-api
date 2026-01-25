package com.labflow.api.model;

import com.labflow.api.model.enums.StatusAtendimento;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "atendimentos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_atendimento", nullable = false)
    private StatusAtendimento statusAtendimento;

    private String tecnicoResponsavel;

    @CreationTimestamp
    @Column(name = "data_atendimento", updatable = false)
    private LocalDateTime dataAtendimento;

    @OneToMany(mappedBy = "atendimento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemAtendimento> itens;

    private boolean orientacaoDomiciliarEntregue = false;
}