package pe.upn.spswagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST - Gestión de Estudiantes")
                        .version("1.0.0")
                        .description("""
                                API desarrollada con Spring Boot 3 + Swagger UI.
                                
                                Permite registrar, consultar, actualizar y eliminar estudiantes.
                                
                                **Integrantes del equipo:**
                                - Standy Omar Alexander Cerna Sanchez
                                - Diego Yerson Alva Alvarez
                                
                                **Endpoints disponibles:**
                                - GET /api/estudiantes → Lista todos los estudiantes
                                - GET /api/estudiantes/{id} → Busca por ID
                                - GET /api/estudiantes/dni/{dni} → Busca por DNI
                                - POST /api/estudiantes → Registra un nuevo estudiante
                                - PUT /api/estudiantes/{id} → Actualiza un estudiante
                                - DELETE /api/estudiantes/{id} → Elimina un estudiante
                                - GET /api/info → Datos del equipo desarrollador
                                """)
                        .contact(new Contact()
                                .name("Standy Omar Alexander Cerna Sanchez y Diego Yerson Alva Alvarez")
                                .email("standy.cerna@upn.pe")
                                .url("https://www.upn.edu.pe"))
                        .license(new License()
                                .name("UPN - Soluciones Web")
                                .url("https://www.upn.edu.pe")));
    }
}