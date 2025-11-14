package com.example.api_orcamento.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.License
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfiguration {

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            // Configura as informações da API que aparecerão na documentação
            .info(
                Info()
                    .title("BD Orcamento")
                    .description("API para trabalho de TAABD - Cairu")
                    .version("1.0.0")
                    .contact(
                        Contact().apply {
                            name = "Leandro Lima"
                            url = "https://github.com/LeandroLima89"
                            email = "teste@email.com"
                        }
                    )
                    // Configura as informações de licença da API
                    .license(
                        License().apply {
                            name = "Apache 2.0"
                            url = "http://www.apache.org/licenses/LICENSE-2.0"
                        }
                    )
            )
    }
}
