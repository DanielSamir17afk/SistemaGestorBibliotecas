package com.daniel.sena.biblioteca_sena.model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Prestamo implements Serializable {
    
    @Id
    private Integer idPrestamo;
    
    @ManyToOne
    private Usuario usuario;
    
    @ManyToOne
    private Empleado empleado;
    
    // MEJORA: Se añade la relación con el Libro que se presta
    @ManyToOne 
    private Libro libro; 
    
    @Temporal(TemporalType.DATE)
    private Date fechaPrestamo;
    
    private String estado;
    
    @Temporal(TemporalType.DATE)
    private Date fechaDevolucion;

    public Prestamo() {
    }

    // Constructor con la nueva relación
    public Prestamo(Integer idPrestamo, Usuario usuario, Empleado empleado, Libro libro, Date fechaPrestamo, String estado, Date fechaDevolucion) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.empleado = empleado;
        this.libro = libro; // Propiedad añadida
        this.fechaPrestamo = fechaPrestamo;
        this.estado = estado;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Integer getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(Integer idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    // Getter y Setter para Libro
    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    // Fin de adición

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
}