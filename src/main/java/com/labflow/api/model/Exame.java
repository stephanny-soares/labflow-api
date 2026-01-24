package com.labflow.api.model;

import com.labflow.api.model.enums.TipoAmostra;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "exames")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Exame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String mnemonico; // Padronizado conforme o JSON

    private String categoria;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_amostra")
    private TipoAmostra tipoAmostra;

    @Column(name = "material_coleta")
    private String materialColeta;

    @Column(name = "prioridade_coleta")
    private Integer prioridadeColeta;

    @Column(name = "tempo_jejum_horas")
    private Integer tempoJejumHoras;

    @Column(name = "instrucao_leiga", columnDefinition = "TEXT")
    private String instrucaoLeiga;

    @Column(name = "instrucao_tecnica", columnDefinition = "TEXT")
    private String instrucaoTecnica;

    @Column(name = "glossario_clinico", columnDefinition = "TEXT")
    private String glossarioClinico;

    @Column(name = "interferentes_comuns", columnDefinition = "TEXT")
    private String interferentesComuns;

    @Builder.Default
    private boolean ativo = true;

    @CreationTimestamp
    @Column(name = "data_criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
}