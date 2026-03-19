package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Categoria.
 * Extiende JpaRepository<Entidad, Tipo_del_ID> para heredar los métodos CRUD básicos.
 * El ID de Categoria es de tipo Integer.
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    // La 'magia' sucede aquí. No se necesita código adicional.
}