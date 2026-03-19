package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Prestamo.
 * Extiende JpaRepository<Entidad, Tipo_del_ID (Integer para idPrestamo)>.
 */
@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {
    // Proporciona automáticamente los métodos CRUD (findAll, save, delete, etc.)
}