//// src/main/java/.../config/WebConfig.java

package com.daniel.sena.biblioteca_sena.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Clase de configuración para habilitar CORS (Cross-Origin Resource Sharing).
 * Esto permite que el frontend de React (en un puerto diferente) pueda acceder
 * a la API REST de Spring Boot.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Habilita CORS globalmente para todos los endpoints (/**)
        registry.addMapping("/**")
                // Permite peticiones desde el puerto de desarrollo estándar de React/Vite
                .allowedOrigins("http://localhost:5173")
                // Permite los métodos necesarios para el CRUD
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*") // Permite cualquier cabecera
                .allowCredentials(true);
    }
}
