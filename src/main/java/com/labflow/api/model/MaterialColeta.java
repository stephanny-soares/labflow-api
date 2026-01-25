package com.labflow.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "materiais_coleta")
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "O nome do material é obrigatório (ex: Tubo Vacutainer)")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "A cor da tampa é vital para a triagem visual")
    private String corTampa;

    private String aditivo;

    private Double volumeRecomendado;

    @Builder.Default
    private boolean ativo = true;

    @CreationTimestamp
    @Column(name = "data_criacao", updatable = false)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime dataAtualizacao;
}