package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Categoria;
import com.daniel.sena.biblioteca_sena.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/api/categorias")
public class CategoriaRestController {

    @Autowired
    private CategoriaRepository categoriaRepository; 

    // Mapea: GET /api/categorias
    @GetMapping
    public List<Categoria> getAllCategorias() {
        return categoriaRepository.findAll();
    }

    // Mapea: POST /api/categorias (Crear nuevo)
    @PostMapping
    public ResponseEntity<Categoria> createCategoria(@RequestBody Categoria categoria) {
        if (categoria.getId() != null && categoriaRepository.existsById(categoria.getId())) {
             return ResponseEntity.badRequest().build();
        }
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Categoria savedCategoria = categoriaRepository.save(categoria);
        return ResponseEntity.ok(savedCategoria); 
    }

    // 💡 AGREGADO: Mapea: PUT /api/categorias (Actualizar existente)
    @PutMapping
    public ResponseEntity<Categoria> updateCategoria(@RequestBody Categoria categoria) {
        // 1. Validar que el ID exista para la actualización
        if (categoria.getId() == null || !categoriaRepository.existsById(categoria.getId())) {
            return ResponseEntity.notFound().build(); 
        }
        // 2. Validación básica
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Categoria updatedCategoria = categoriaRepository.save(categoria);
        return ResponseEntity.ok(updatedCategoria); 
    }

    // Mapea: DELETE /api/categorias/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategoria(@PathVariable Integer id) {
        if (!categoriaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        categoriaRepository.deleteById(id);
        
        return ResponseEntity.noContent().build();
    }
}
