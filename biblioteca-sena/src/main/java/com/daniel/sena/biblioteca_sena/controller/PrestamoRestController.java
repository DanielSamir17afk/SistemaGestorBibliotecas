package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Prestamo;
import com.daniel.sena.biblioteca_sena.model.Usuario;
import com.daniel.sena.biblioteca_sena.model.Empleado;
import com.daniel.sena.biblioteca_sena.model.Libro;

import com.daniel.sena.biblioteca_sena.repository.PrestamoRepository;
import com.daniel.sena.biblioteca_sena.repository.UsuarioRepository; 
import com.daniel.sena.biblioteca_sena.repository.EmpleadoRepository; 
import com.daniel.sena.biblioteca_sena.repository.LibroRepository; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/prestamos") 
public class PrestamoRestController {

    @Autowired
    private PrestamoRepository prestamoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private EmpleadoRepository empleadoRepository;
    @Autowired
    private LibroRepository libroRepository; 

    // Mapea: GET /api/prestamos
    @GetMapping
    public List<Prestamo> getAllPrestamos() {
        return prestamoRepository.findAll();
    }
    
    // LÓGICA COMÚN: MANEJA VALIDACIÓN Y RELACIONES
    private ResponseEntity<Prestamo> handleSavePrestamo(Prestamo prestamo, boolean isUpdate) {
        // Validación básica
        if (prestamo.getFechaPrestamo() == null || prestamo.getEstado() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        
        // Validar y establecer la relación Usuario
        Usuario usuario = usuarioRepository.findById(prestamo.getUsuario().getId())
            .orElse(null);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); 
        }
        prestamo.setUsuario(usuario);
        
        // Validar y establecer la relación Empleado
        Empleado empleado = empleadoRepository.findById(prestamo.getEmpleado().getId())
            .orElse(null);
        if (empleado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); 
        }
        prestamo.setEmpleado(empleado);
        
        // Validar y establecer la relación Libro
        Libro libro = libroRepository.findById(prestamo.getLibro().getIsbn())
            .orElse(null);
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); 
        }
        prestamo.setLibro(libro);

        // Lógica de negocio (aquí iría la verificación de disponibilidad si fuera necesario)
        
        Prestamo savedPrestamo = prestamoRepository.save(prestamo);
        return ResponseEntity.ok(savedPrestamo);
    }
    
    // Mapea: POST /api/prestamos (Crear nuevo préstamo)
    @PostMapping
    public ResponseEntity<Prestamo> createPrestamo(@RequestBody Prestamo prestamo) {
        // No debería tener ID en la creación, pero si lo tiene y existe, es error.
        if (prestamo.getIdPrestamo() != null && prestamoRepository.existsById(prestamo.getIdPrestamo())) {
            return ResponseEntity.badRequest().body(null);
        }
        return handleSavePrestamo(prestamo, false);
    }

    // 💡 AGREGADO: Mapea: PUT /api/prestamos (Actualizar préstamo existente)
    @PutMapping 
    public ResponseEntity<Prestamo> updatePrestamo(@RequestBody Prestamo prestamo) {
        // Aseguramos que el ID exista para actualizar
        if (prestamo.getIdPrestamo() == null || !prestamoRepository.existsById(prestamo.getIdPrestamo())) {
            return ResponseEntity.notFound().build(); 
        }
        return handleSavePrestamo(prestamo, true);
    }

    // Mapea: DELETE /api/prestamos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrestamo(@PathVariable Integer id) {
        if (!prestamoRepository.existsById(id)) {
            return ResponseEntity.notFound().build(); 
        }
        prestamoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
