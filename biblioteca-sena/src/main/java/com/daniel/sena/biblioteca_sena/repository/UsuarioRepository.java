package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// La interfaz extiende JpaRepository<Entidad, Tipo_del_ID>
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    // Con esto, ya tienes disponibles métodos como:
    // .findAll()
    // .save(Usuario)
    // .findById(Integer)
    // .deleteById(Integer)
}
