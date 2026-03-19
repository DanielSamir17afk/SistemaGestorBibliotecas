package com.daniel.sena.biblioteca_sena.controller;

import com.daniel.sena.biblioteca_sena.model.Usuario;
import com.daniel.sena.biblioteca_sena.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios") // Mapeo base: http://localhost:8080/usuarios
public class UsuarioController {

    // Spring inyecta automáticamente el repositorio (la "conexión" con la DB)
    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Mapea: GET /usuarios o GET /usuarios?id=X (para editar)
     * Muestra la tabla de usuarios y pre-carga el formulario si se está editando.
     */
    @GetMapping
    public String listarYFormulario(Model model, 
                                    @RequestParam(required = false) Integer id) {
        
        // 1. Listar todos los usuarios para la tabla
        model.addAttribute("listaUsuarios", usuarioRepository.findAll());
        
        // 2. Lógica para el formulario (Agregar vs. Editar)
        if (id != null) {
            // Modo Edición: busca el usuario por ID y lo pasa al formulario
            Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
            if (usuarioOptional.isPresent()) {
                model.addAttribute("usuario", usuarioOptional.get());
            } else {
                // Si el ID no existe, vuelve al modo Agregar
                model.addAttribute("usuario", new Usuario());
            }
        } else {
            // Modo Agregar: pasa un objeto Usuario vacío al formulario
            model.addAttribute("usuario", new Usuario());
        }
        
        // El controlador retorna el nombre del template de Thymeleaf
        return "usuarios"; 
    }
    
    /**
     * Mapea: POST /usuarios/guardar
     * Recibe los datos del formulario y realiza INSERT o UPDATE.
     */
    @PostMapping("/guardar")
    // @ModelAttribute automáticamente mapea los campos del formulario al objeto Usuario
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        
        // Si el ID es nulo (nuevo registro), establece la fecha de registro actual
            if (usuario.getId() == null) { 
                usuario.setFechaRegistro(new Date());
            }
        
        // JpaRepository.save() hace la magia: INSERT si el ID es nulo/cero, UPDATE si existe.
        usuarioRepository.save(usuario);
        
        // Redirige al método GET para mostrar la lista actualizada
        return "redirect:/usuarios"; 
    }

    /**
     * Mapea: GET /usuarios/eliminar/{id}
     * Elimina el registro por su ID.
     */
    @GetMapping("/eliminar/{id}")
    // @PathVariable toma el {id} de la URL
    public String eliminarUsuario(@PathVariable Integer id) {
        usuarioRepository.deleteById(id);
        return "redirect:/usuarios";
    }
}