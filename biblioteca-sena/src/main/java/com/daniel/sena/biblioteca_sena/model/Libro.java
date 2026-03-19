package com.daniel.sena.biblioteca_sena.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Libro implements Serializable {

    @Id
    private String isbn;
    private String titulo;
    private String editorial;
    private Integer copias;
    private String estado;
    
    // CORRECCIÓN: Un libro tiene UN autor, pero un autor tiene MUCHOS libros
    @ManyToOne 
    private Autor autor;
    
    // MEJORA: Un libro pertenece a UNA categoría, pero una categoría tiene MUCHOS libros
    @ManyToOne
    private Categoria categoria;
    
    // Constructores, Getters y Setters
    public Libro() {
    }

    // Constructor sin las relaciones
    public Libro(String isbn, String titulo, String editorial, Integer copias, String estado) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.copias = copias;
        this.estado = estado;
    }
    
    // Constructor con todas las propiedades (incluyendo relaciones)
    public Libro(String isbn, String titulo, String editorial, Integer copias, String estado, Autor autor, Categoria categoria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.copias = copias;
        this.estado = estado;
        this.autor = autor;
        this.categoria = categoria;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public Integer getCopias() {
        return copias;
    }

    public void setCopias(Integer copias) {
        this.copias = copias;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Autor getAutor() {
        return autor;
    }
    
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}