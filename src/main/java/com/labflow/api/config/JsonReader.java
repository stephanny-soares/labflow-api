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


    public <T> List<T> readList(String path, TypeReference<List<T>> typeReference) {
        try {
            Resource resource = resourceLoader.getResource("classpath:" + path);
            try (InputStream is = resource.getInputStream()) {
                return objectMapper.readValue(is, typeReference);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro crítico ao carregar dados do arquivo JSON: " + path, e);
        }
    }
}