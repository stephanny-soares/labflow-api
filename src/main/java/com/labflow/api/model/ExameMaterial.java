package com.labflow.api.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exame_material")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExameMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "exame_id", nullable = false)
    private Exame exame;

    @ManyToOne
    @JoinColumn(name = "material_id", nullable = false)
    private MaterialColeta material;

    private Integer quantidade = 1;
}