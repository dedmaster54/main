package com.example.bookstore.dal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;
    private String isbn;
    private Integer annioPublicacion;
    @ManyToOne
    @JoinColumn(name="autor_id")
    private Autor autor;
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public Integer getAnnioPublicacion() {
        return annioPublicacion;
    }
    public void setAnnioPublicacion(Integer annioPublicacion) {
        this.annioPublicacion = annioPublicacion;
    }
    public Autor getAutor() {
        return autor;
    }
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    public Libro(long id, String title, String isbn, Integer annioPublicacion, Autor autor) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.annioPublicacion = annioPublicacion;
        this.autor = autor;
    }
    
}
