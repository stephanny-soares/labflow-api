package com.labflow.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "FlowLab API",
                version = "v1",
                description = "API do sistema FlowLab"
        )
)
public class OpenApiConfig {
}
