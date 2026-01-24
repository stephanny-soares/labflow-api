package com.labflow.api.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.labflow.api.dto.ExameDTO;
import com.labflow.api.model.Exame;
import com.labflow.api.repository.ExameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ExameRepository exameRepo;
    private final JsonReader jsonReader; // Injetando o nosso leitor novo

    @Override
    public void run(String... args) {
        if (exameRepo.count() == 0) {
            System.out.println(">> [LabFlow] Iniciando importação profissional de exames...");

            // 1. Lê o JSON e transforma em DTOs
            List<ExameDTO> dtos = jsonReader.readList("data/exames.json", new TypeReference<List<ExameDTO>>() {});

            // 2. Transforma (Mapeia) DTOs para Entidades
            List<Exame> exames = dtos.stream().map(this::convertToEntity).collect(Collectors.toList());

            // 3. Salva no banco
            exameRepo.saveAll(exames);

            System.out.println(">> [LabFlow] " + exames.size() + " exames importados via DTO com sucesso!");
        }
    }

    // Método auxiliar para converter DTO em Entidade (Padrão de Mercado)
    private Exame convertToEntity(ExameDTO dto) {
        return Exame.builder()
                .mnemonico(dto.mnemonico())
                .nome(dto.nome())
                .categoria(dto.categoria())
                .tipoAmostra(dto.tipoAmostra())
                .materialColeta(dto.materialColeta())
                .prioridadeColeta(dto.prioridadeColeta())
                .tempoJejumHoras(dto.tempoJejumHoras())
                .instrucaoLeiga(dto.instrucaoLeiga())
                .instrucaoTecnica(dto.instrucaoTecnica())
                .glossarioClinico(dto.glossarioClinico())
                .interferentesComuns(dto.interferentesComuns())
                .ativo(dto.ativo())
                .build();
    }
}