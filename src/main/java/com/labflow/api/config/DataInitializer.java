package com.labflow.api.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.labflow.api.dto.ExameDTO;
import com.labflow.api.model.Exame;
import com.labflow.api.model.MaterialColeta; // Importante
import com.labflow.api.repository.ExameRepository;
import com.labflow.api.repository.MaterialColetaRepository; // Importante
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ExameRepository exameRepo;
    private final MaterialColetaRepository materialRepo;
    private final JsonReader jsonReader;

    @Override
    public void run(String... args) {
        if (exameRepo.count() == 0) {
            System.out.println(">> [LabFlow] Iniciando importação profissional de exames...");

            List<ExameDTO> dtos = jsonReader.readList("data/exames.json", new TypeReference<List<ExameDTO>>() {});

            List<Exame> exames = dtos.stream().map(this::convertToEntity).collect(Collectors.toList());

            exameRepo.saveAll(exames);
            System.out.println(">> [LabFlow] " + exames.size() + " exames importados via DTO com sucesso!");
        }
    }

    private Exame convertToEntity(ExameDTO dto) {
        MaterialColeta materialObj = materialRepo.findByNome(dto.materialColeta()).orElse(null);

        return Exame.builder()
                .mnemonico(dto.mnemonico())
                .nome(dto.nome())
                .categoria(dto.categoria())
                .tipoAmostra(dto.tipoAmostra())
                .material(materialObj)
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