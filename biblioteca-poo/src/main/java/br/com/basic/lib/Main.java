package br.com.basic.lib;


import br.com.basic.lib.controllers.LivroController;
import br.com.basic.lib.repositories.LivroRepositorio;
import br.com.basic.lib.services.LivroService;

public class Main
{
    public static void main(String[] args) {
        LivroRepositorio repo = new LivroRepositorio();
        LivroService service = new LivroService(repo);
        LivroController controller = new LivroController(service);

        controller.iniciar();
    }
}
