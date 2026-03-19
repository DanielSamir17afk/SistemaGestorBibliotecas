package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Autor;
import com.daniel.sena.biblioteca_sena.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/api/autores")
public class AutorRestController {

    @Autowired
    private AutorRepository autorRepository; 

    // Mapea: GET /api/autores
    @GetMapping
    public List<Autor> getAllAutores() {
        return autorRepository.findAll();
    }

    // Mapea: POST /api/autores (Crear nuevo)
    @PostMapping
    public ResponseEntity<Autor> createAutor(@RequestBody Autor autor) {
        // Aseguramos que no se intente crear con un ID existente
        if (autor.getId() != null && autorRepository.existsById(autor.getId())) {
             return ResponseEntity.badRequest().build();
        }
        if (autor.getNombre() == null || autor.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        Autor savedAutor = autorRepository.save(autor);
        return ResponseEntity.ok(savedAutor); 
    }
    
    // 💡 AGREGADO: Mapea: PUT /api/autores (Actualizar existente)
    @PutMapping
    public ResponseEntity<Autor> updateAutor(@RequestBody Autor autor) {
        // 1. Validar que el ID exista para la actualización
        if (autor.getId() == null || !autorRepository.existsById(autor.getId())) {
            return ResponseEntity.notFound().build(); 
        }
        // 2. Validación básica
        if (autor.getNombre() == null || autor.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Autor updatedAutor = autorRepository.save(autor);
        return ResponseEntity.ok(updatedAutor);
    }

    // Mapea: DELETE /api/autores/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAutor(@PathVariable Integer id) {
        if (!autorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        autorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}