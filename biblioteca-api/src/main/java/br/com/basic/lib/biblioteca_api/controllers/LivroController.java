package br.com.basic.lib.biblioteca_api.controllers;

import br.com.basic.lib.biblioteca_api.models.LivroModel;
import br.com.basic.lib.biblioteca_api.services.LivroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LivroModel> cadastrar (@RequestBody LivroModel livro) {
        return ResponseEntity.ok(service.salvar(livro));
    }

    @GetMapping
    public ResponseEntity<List<LivroModel>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroModel> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<LivroModel>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(service.buscarPorTitulo(titulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover (@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
