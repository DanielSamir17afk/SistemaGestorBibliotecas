package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Usuario;
import com.daniel.sena.biblioteca_sena.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.Date;
import java.util.List;
import java.util.Optional; // Necesario para buscar el registro existente

@RestController 
@RequestMapping("/api/usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Mapea: GET /api/usuarios
    @GetMapping
    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    // Mapea: POST /api/usuarios (Crear nuevo usuario)
    @PostMapping
    public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        // Aseguramos que no se intente crear con un ID existente
        if (usuario.getId() != null && usuarioRepository.existsById(usuario.getId())) {
             return ResponseEntity.badRequest().build();
        }
        
        // Lógica: Solo asigna la fecha de registro en la CREACIÓN
        usuario.setFechaRegistro(new Date());
        
        Usuario savedUsuario = usuarioRepository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUsuario);
    }

    // 💡 AGREGADO: Mapea: PUT /api/usuarios (Actualizar usuario existente)
    @PutMapping 
    public ResponseEntity<Usuario> updateUsuario(@RequestBody Usuario usuario) {
        if (usuario.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        Optional<Usuario> existingUsuarioOpt = usuarioRepository.findById(usuario.getId());
        
        // 1. Validar que el ID exista para la actualización
        if (existingUsuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build(); 
        }
        
        // 2. Preservar la fecha de registro original del objeto existente
        usuario.setFechaRegistro(existingUsuarioOpt.get().getFechaRegistro());
        
        Usuario updatedUsuario = usuarioRepository.save(usuario);
        return ResponseEntity.ok(updatedUsuario);
    }

    // Mapea: DELETE /api/usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Integer id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}