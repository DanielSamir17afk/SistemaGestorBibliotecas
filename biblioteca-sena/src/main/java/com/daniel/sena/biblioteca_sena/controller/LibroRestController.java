package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Libro;
import com.daniel.sena.biblioteca_sena.model.Autor;
import com.daniel.sena.biblioteca_sena.model.Categoria;
import com.daniel.sena.biblioteca_sena.repository.LibroRepository;
import com.daniel.sena.biblioteca_sena.repository.AutorRepository;
import com.daniel.sena.biblioteca_sena.repository.CategoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional; 

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/libros") 
public class LibroRestController {

    @Autowired
    private LibroRepository libroRepository;
    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private CategoriaRepository categoriaRepository; 

    // Mapea: GET /api/libros
    @GetMapping
    public List<Libro> getAllLibros() {
        return libroRepository.findAll();
    }
    
    // LÓGICA COMÚN: MANEJA VALIDACIÓN Y RELACIONES (Reutilizada por POST y PUT)
    private ResponseEntity<Libro> handleSaveLibro(Libro libro) {
         // Validación básica
        if (libro.getIsbn() == null || libro.getIsbn().trim().isEmpty() || libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        
        // Establecer la relación Autor
        if (libro.getAutor() == null || libro.getAutor().getId() == 0) {
             return ResponseEntity.badRequest().body(null); 
        }
        Optional<Autor> autorOpt = autorRepository.findById(libro.getAutor().getId());
        if (autorOpt.isEmpty()) {
             return ResponseEntity.badRequest().body(null); 
        }
        libro.setAutor(autorOpt.get());
        
        // Establecer la relación Categoria
        if (libro.getCategoria() == null || libro.getCategoria().getId() == 0) {
            return ResponseEntity.badRequest().body(null); 
        }
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(libro.getCategoria().getId());
        if (categoriaOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(null); 
        }
        libro.setCategoria(categoriaOpt.get());

        // Guardar el Libro
        Libro savedLibro = libroRepository.save(libro);
        return ResponseEntity.ok(savedLibro);
    }
    
    // Mapea: POST /api/libros (Crear nuevo libro)
    @PostMapping
    public ResponseEntity<Libro> createLibro(@RequestBody Libro libro) {
         // Si el libro ya existe (por ISBN), no debería usarse POST.
         if (libroRepository.existsById(libro.getIsbn())) {
             return ResponseEntity.badRequest().build(); 
         }
         return handleSaveLibro(libro);
    }

    // 💡 AGREGADO: Mapea: PUT /api/libros (Actualizar libro existente)
    @PutMapping 
    public ResponseEntity<Libro> updateLibro(@RequestBody Libro libro) {
        // Aseguramos que el libro exista para actualizar
        if (!libroRepository.existsById(libro.getIsbn())) {
            return ResponseEntity.notFound().build(); 
        }
        // Reutilizamos la lógica de guardado
        return handleSaveLibro(libro);
    }

    // Mapea: DELETE /api/libros/{isbn}
    @DeleteMapping("/{isbn}")
    public ResponseEntity<Void> deleteLibro(@PathVariable String isbn) {
        if (!libroRepository.existsById(isbn)) {
            return ResponseEntity.notFound().build(); 
        }
        libroRepository.deleteById(isbn);
        return ResponseEntity.noContent().build();
    }
}