package br.com.basic.lib;

import br.com.basic.lib.repositories.LivroRepositorio;
import br.com.basic.lib.models.LivroModel;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;


public class LivroRepositorioTest {
    @Test
    void deveSalvarEListar() {
        LivroRepositorio repo = new LivroRepositorio();
        LivroModel l = new LivroModel(null, "Java Guia", "123", "Autor");
        LivroModel salvo = repo.salvar(l);
        assertNotNull(salvo.getId());
        assertEquals(1, repo.listarTodos().size());
    }
}
