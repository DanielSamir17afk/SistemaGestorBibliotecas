package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Autor.
 * Extiende JpaRepository<Entidad, Tipo_del_ID>
 * Esto proporciona todos los métodos CRUD básicos.
 */
@Repository
public interface AutorRepository extends JpaRepository<Autor, Integer> {
    // La 'magia' sucede aquí. No se necesita código adicional para las operaciones básicas.
}