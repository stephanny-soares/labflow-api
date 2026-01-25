package com.labflow.api.config;

import com.labflow.api.model.Exame;
import com.labflow.api.model.MaterialColeta;
import com.labflow.api.repository.ExameRepository;
import com.labflow.api.repository.MaterialColetaRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final ExameRepository exameRepository;
    private final MaterialColetaRepository materialRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        seedMateriais();
        seedExames();
    }

    private void seedMateriais() {
        if (materialRepository.count() == 0) {
            List<MaterialColeta> materiais = List.of(
                    MaterialColeta.builder().nome("Tubo EDTA").corTampa("Roxo").aditivo("K3EDTA").volumeRecomendado(4.0).ativo(true).build(),
                    MaterialColeta.builder().nome("Tubo Gel Separador").corTampa("Amarelo").aditivo("Gel + Ativador").volumeRecomendado(5.0).ativo(true).build(),
                    MaterialColeta.builder().nome("Tubo Citrato").corTampa("Azul").aditivo("Citrato de Sódio").volumeRecomendado(3.2).ativo(true).build()
            );
            materialRepository.saveAll(materiais);
            System.out.println("✅ Materiais de coleta importados com sucesso!");
        }
    }

    private void seedExames() {
        if (exameRepository.count() == 0) {
            try {
                InputStream inputStream = TypeReference.class.getResourceAsStream("/data/exames.json");
                List<Exame> exames = objectMapper.readValue(inputStream, new TypeReference<List<Exame>>() {});
                exameRepository.saveAll(exames);
                System.out.println("✅ Catálogo de exames importado via JSON!");
            } catch (Exception e) {
                System.out.println("⚠️ Erro ao importar exames: " + e.getMessage());
            }
        }
    }
}