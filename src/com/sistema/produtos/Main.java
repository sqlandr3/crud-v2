package com.sistema.produtos;

import com.sistema.produtos.repository.InMemoryProdutoRepository;
import com.sistema.produtos.repository.ProdutoRepository;
import com.sistema.produtos.service.ProdutoService;
import com.sistema.produtos.ui.ConsoleMenu;
import com.sistema.produtos.ui.InputReader;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ProdutoRepository repository = new InMemoryProdutoRepository();
            ProdutoService service = new ProdutoService(repository);
            InputReader inputReader = new InputReader(scanner);
            ConsoleMenu menu = new ConsoleMenu(service, inputReader);

            menu.iniciar();
        }
    }
}
