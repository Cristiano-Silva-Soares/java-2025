package br.com.basic.lib.biblioteca_api.models;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class LivroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String isbn;
    private String autor;

    public LivroModel() {}

    public LivroModel(String titulo, String isbn, String autor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public String getAutor() { return autor; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIsbn (String isbn) { this.isbn = isbn; }
    public void setAutor (String autor) { this.autor = autor; }

    @Override
    public String toString() {
        return id + " - " + titulo + " (" + autor + ")";
    }
}
