package br.com.basic.lib.biblioteca_api.repositories;

import br.com.basic.lib.biblioteca_api.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
    List<LivroModel> findByTituloContainingIgnoreCase(String titulo);
}
