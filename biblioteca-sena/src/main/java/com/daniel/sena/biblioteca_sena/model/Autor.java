package com.daniel.sena.biblioteca_sena.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore; // Importar JsonIgnore

@Entity
public class Autor implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String nacionalidad;
    private String biografia;
    
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;

// Mapeo bidireccional: Un autor tiene MUCHOS libros
    // La anotación @JsonIgnore es crucial para evitar la recursión infinita (StackOverflowError)
    @JsonIgnore // <--- AÑADIR ESTA ANOTACIÓN
    @OneToMany(mappedBy = "autor") 
    private List<Libro> libros;
    
    // Constructores, Getters y Setters
    public Autor() {
    }

    public Autor(Integer id, String nombre, String nacionalidad, String biografia, Date fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.biografia = biografia;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }
}
