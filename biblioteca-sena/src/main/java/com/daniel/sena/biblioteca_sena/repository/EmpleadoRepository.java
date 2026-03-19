package com.daniel.sena.biblioteca_sena.repository;

import com.daniel.sena.biblioteca_sena.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Empleado.
 * Extiende JpaRepository<Entidad, Tipo_del_ID> para heredar los métodos CRUD básicos.
 * Asume que el ID de Empleado es de tipo Integer.
 */
@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
    // No se necesita código adicional aquí para las operaciones básicas (findAll, save, delete).
}
