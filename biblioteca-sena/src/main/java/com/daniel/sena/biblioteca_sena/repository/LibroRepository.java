package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Libro.
 * Extiende JpaRepository<Entidad, Tipo_del_ID>.
 * El ID (isbn) es de tipo String.
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, String> {
    // No se necesita código adicional aquí para las operaciones básicas (CRUD).
}