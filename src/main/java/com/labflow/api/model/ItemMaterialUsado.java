package com.labflow.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "itens_materiais_usados")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemMaterialUsado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_atendimento_id", nullable = false)
    private ItemAtendimento itemAtendimento;

    @ManyToOne
    @JoinColumn(name = "material_id", nullable = false)
    private MaterialColeta material;

    private String lote; // Rastreabilidade sanitária

    private Integer quantidadeUsada;

    @CreationTimestamp
    private LocalDateTime dataRegistro;
}