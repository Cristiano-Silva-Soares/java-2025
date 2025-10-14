package br.com.basic.lib.controllers;

import br.com.basic.lib.models.LivroModel;
import br.com.basic.lib.services.LivroService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class LivroController {
    private LivroService service;
    private final Scanner scanner = new Scanner(System.in);

    public LivroController(LivroService service) {
        this.service = service;
    }

    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                case 2:
                    listarLivros();
                case 3:
                    buscarPorId();
                case 4:
                    removerLivro();
                case 0:
                    System.out.println("Saindo.... Até mais!");
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n===== MENU BIBLIOTECA =====");
        System.out.println("1. Cadastrar livro");
        System.out.println("2. Listar todos os livros");
        System.out.println("3. Buscar livro por título");
        System.out.println("4. Buscar livro por ID");
        System.out.println("5. Remover livro");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void cadastrarLivro() {
        System.out.println("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        try {
            LivroModel novo = service.cadastrarLivro(titulo, isbn, autor);
            System.out.println("✅ Livro cadastrado com sucesso: " + novo);
        } catch (Exception e) {
            System.out.println("⚠️ Erro: " + e.getMessage());
        }
    }

    private void listarLivros() {
        System.out.println("Digite o termo: ");
        String termo = scanner.nextLine();

        List<LivroModel> livros = service.listarLivros(termo);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado....");
        } else {
            System.out.println("\n📚 Lista de livros:");
            livros.forEach(System.out::println);
        }
    }

    private void buscarPorId() {
        System.out.println("Digite o ID: ");

        try {
            Long id = Long.parseLong(scanner.nextLine());
            Optional<LivroModel> livro = service.buscarPorId(id);

            if (livro.isPresent()) {
                System.out.println("📘 Livro encontrado: " + livro.get());
            } else {
                System.out.println("Livro não encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️ ID inválido.");
        }
    }

    private void removerLivro() {
        System.out.println("Digite o ID do livro para remover: ");

        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.removerLivro(id);
            System.out.println("🗑️ Livro removido com sucesso!");
        } catch (Exception e) {
            System.out.println("⚠️ Erro: " + e.getMessage());
        }
    }

}
