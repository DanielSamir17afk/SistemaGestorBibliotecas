package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Empleado;
import com.daniel.sena.biblioteca_sena.repository.EmpleadoRepository; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    @Autowired
    private EmpleadoRepository empleadoRepository; 

    // Mapea: GET /api/empleados
    @GetMapping
    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    // Mapea: POST /api/empleados (Crear nuevo)
    @PostMapping
    public ResponseEntity<Empleado> createEmpleado(@RequestBody Empleado empleado) {
        if (empleado.getId() != null && empleadoRepository.existsById(empleado.getId())) {
             return ResponseEntity.badRequest().build();
        }
        if (empleado.getNombre() == null || empleado.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Empleado savedEmpleado = empleadoRepository.save(empleado);
        return ResponseEntity.ok(savedEmpleado); 
    }
    
    // 💡 AGREGADO: Mapea: PUT /api/empleados (Actualizar existente)
    @PutMapping
    public ResponseEntity<Empleado> updateEmpleado(@RequestBody Empleado empleado) {
        // 1. Validar que el ID exista para la actualización
        if (empleado.getId() == null || !empleadoRepository.existsById(empleado.getId())) {
            return ResponseEntity.notFound().build(); 
        }
        // 2. Validación básica
        if (empleado.getNombre() == null || empleado.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Empleado updatedEmpleado = empleadoRepository.save(empleado);
        return ResponseEntity.ok(updatedEmpleado);
    }

    // Mapea: DELETE /api/empleados/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable Integer id) {
        if (!empleadoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        empleadoRepository.deleteById(id);
        
        return ResponseEntity.noContent().build();
    }
}
