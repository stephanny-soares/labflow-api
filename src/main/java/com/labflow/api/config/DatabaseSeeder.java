package com.labflow.api.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.labflow.api.dto.ExameDTO;
import com.labflow.api.model.Exame;
import com.labflow.api.repository.ExameRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DatabaseSeeder implements CommandLineRunner {

    private final ExameRepository repository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            log.info("Iniciando importação automática de exames via JSON...");

            try (InputStream is = getClass().getResourceAsStream("/data/exames.json")) {
                if (is == null) {
                    log.error("Arquivo exames.json não encontrado no caminho resources/data/");
                    return;
                }

                List<ExameDTO> dtos = objectMapper.readValue(is, new TypeReference<List<ExameDTO>>() {});

                List<Exame> exames = dtos.stream().map(dto -> {
                    Exame exame = new Exame();
                    BeanUtils.copyProperties(dto, exame);
                    return exame;
                }).toList();

                repository.saveAll(exames);
                log.info("✅ Sucesso: {} exames foram importados para o banco de dados.", exames.size());
            } catch (Exception e) {
                log.error("Falha ao carregar semente de exames: {}", e.getMessage());
            }
        }
    }
}