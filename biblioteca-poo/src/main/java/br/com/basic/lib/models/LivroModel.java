package br.com.basic.lib.models;

import java.util.Objects;


public class LivroModel {
    private Long id;
    private String titulo;
    private String isbn;
    private String autor;

    public LivroModel(Long id, String titulo, String isbn, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
    }

    //getters
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LivroModel)) return false;
        LivroModel l = (LivroModel) o;
        return Objects.equals(isbn, l.isbn);
    }

    @Override
    public int hashCode() {return Objects.hash(isbn);}

    @Override
    public String toString() {
        return id + " - " + titulo + " (" + autor + ")";
    }
}
