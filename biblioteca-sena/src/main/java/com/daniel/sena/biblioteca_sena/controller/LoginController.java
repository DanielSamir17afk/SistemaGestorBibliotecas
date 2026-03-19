package com.daniel.sena.biblioteca_sena.controller;

// src/main/java/com/tudominio/controladores/LoginController.java
// (Ajusta la ruta del paquete según tu proyecto)

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth") // Endpoint base
// IMPORTANTE: Ajusta el origen (URL y puerto) de tu frontend React
@CrossOrigin(origins = "http://localhost:5173") 
public class LoginController {

    /**
     * Maneja la solicitud POST de login.
     * @param credenciales Mapa que contiene "username" y "password".
     * @return 200 OK si las credenciales son correctas, 401 Unauthorized en caso contrario.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.get("username");
        String password = credenciales.get("password");

        // Lógica de Verificación (Hardcodeada) - ESTO ESTÁ AHORA EN EL BACKEND
        if ("admin".equals(username) && "1234".equals(password)) {
            // Éxito: Devuelve una respuesta 200 OK
            System.out.println("Login exitoso para el usuario: " + username);
            return ResponseEntity.ok(
                Map.of("message", "Login exitoso", 
                       "token", "fake-jwt-token") // Se simula la devolución de un token
            );
        } else {
            // Fallo: Devuelve una respuesta 401 Unauthorized
            System.out.println("Intento de login fallido para el usuario: " + username);
            return ResponseEntity.status(401).body(
                Map.of("message", "Usuario o contraseña incorrectos")
            );
        }
    }
}
