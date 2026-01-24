package com.labflow.api.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JsonReader {

    private final ObjectMapper objectMapper;
    private final ResourceLoader resourceLoader;

    /**
     * Lê uma lista de objetos a partir de um arquivo JSON localizado em src/main/resources
     */
    public <T> List<T> readList(String path, TypeReference<List<T>> typeReference) {
        try {
            Resource resource = resourceLoader.getResource("classpath:" + path);
            try (InputStream is = resource.getInputStream()) {
                return objectMapper.readValue(is, typeReference);
            }
        } catch (Exception e) {
            // Lança uma exceção clara caso o arquivo não exista ou o JSON esteja mal formatado
            throw new RuntimeException("Erro crítico ao carregar dados do arquivo JSON: " + path, e);
        }
    }
}