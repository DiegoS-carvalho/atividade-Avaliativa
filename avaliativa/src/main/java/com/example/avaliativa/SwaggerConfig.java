
package com.example.avaliativa;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI configurarSwagger() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Avaliativa")
                        .description("API de gerenciamento de alunos, cursos e matrículas")
                        .version("1.0.0"));
    }
}
