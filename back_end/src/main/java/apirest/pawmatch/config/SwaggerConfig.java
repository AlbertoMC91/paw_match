package apirest.pawmatch.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PawMatch API")
                        .description("""
                                API REST de PawMatch 🐾  
                                
                                Permite la gestión de:
                                - Usuarios
                                - Protectoras
                                - Mascotas
                                - Likes (Me gusta)
                                - Matches
                                - Mensajería
                                
                                Autenticación mediante JWT (Bearer Token).
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipo PawMatch")
                                .email("albertomontero.billy@gmail.com")
                        )
                )
                // Seguridad global JWT
                .addSecurityItem(
                        new SecurityRequirement().addList("bearerAuth")
                )
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        "bearerAuth",
                                        new SecurityScheme()
                                                .name("Authorization")
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                                .description("Introduce el token JWT como: Bearer {token}")
                                )
                );
    }
}