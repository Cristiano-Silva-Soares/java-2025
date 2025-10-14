package br.com.basic.lib.services;

import br.com.basic.lib.repositories.LivroRepositorio;
import br.com.basic.lib.models.LivroModel;

import java.util.List;
import java.util.Optional;

public class LivroService {

    private final LivroRepositorio repositorio;

    public LivroService(LivroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public LivroModel cadastrarLivro (String titulo, String isbn, String autor) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode estar vazio.");
        }

        if(isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("O ISBN não pode estar vazio.");
        }

        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O Autor não pode estar vazio.");
        }

        boolean jaExiste = repositorio.listarTodos().stream()
                .anyMatch(l -> l.getIsbn().equalsIgnoreCase(isbn));

        if (jaExiste) {
            throw new IllegalStateException("Já existe um livro cadastrado com este ISB");
        }

        LivroModel novoLivro = new LivroModel(null, titulo, isbn, autor);

        return repositorio.salvar(novoLivro);
    }

    public Optional<LivroModel> buscarPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        return repositorio.buscarPorId(id);
    }

    public List<LivroModel> listarLivros(String termo) {
        if(termo == null || termo.trim().isEmpty()) {
            throw new IllegalArgumentException("O termo de busca não pode estar vazio.");
        }
        return repositorio.buscarPorTitulo(termo);
    }

    public void removerLivro(Long id) {
        Optional<LivroModel> livro = repositorio.buscarPorId(id);

        if (!livro.isPresent()) {
            throw new IllegalStateException("Livro não encontrado para exclusão.");
        }

        repositorio.listarTodos().remove(livro.get());
    }
}
