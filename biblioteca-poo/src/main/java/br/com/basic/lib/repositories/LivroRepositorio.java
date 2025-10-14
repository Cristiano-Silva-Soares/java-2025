package br.com.basic.lib.repositories;

import br.com.basic.lib.models.LivroModel;

import java.util.*;
import java.util.stream.Collectors;

public class LivroRepositorio {
    private final Map<Long, LivroModel> mapa = new HashMap<>();
    private long seq = 1;

    public LivroModel salvar(LivroModel livro) {
        if(livro.getId() == null) {
            livro = new LivroModel(seq++, livro.getTitulo(), livro.getIsbn(), livro.getAutor());
        }
        mapa.put(livro.getId(), livro);
        return livro;
    }

    public Optional<LivroModel> buscarPorId(Long id) {
        return Optional.ofNullable(mapa.get(id));
    }

    public List<LivroModel> listarTodos() {
        return new ArrayList<>(mapa.values());
    }

    public List<LivroModel> buscarPorTitulo(String termo) {
        return mapa.values().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(termo.toLowerCase()))
                .collect(Collectors.toList());
    }
}
