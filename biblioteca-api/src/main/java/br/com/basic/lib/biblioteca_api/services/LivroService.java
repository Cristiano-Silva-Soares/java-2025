package br.com.basic.lib.biblioteca_api.services;

import br.com.basic.lib.biblioteca_api.models.LivroModel;
import br.com.basic.lib.biblioteca_api.repositories.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public LivroModel salvar(LivroModel livro) {
        return repository.save(livro);
    }

    public List<LivroModel> listar() {
        return repository.findAll();
    }

    public Optional<LivroModel> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<LivroModel> buscarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }
}
