package com.sistema.produtos.ui;

import com.sistema.produtos.domain.Produto;
import com.sistema.produtos.service.ProdutoService;

import java.util.List;

public class ConsoleMenu {

    private static final int OPCAO_ADICIONAR = 1;
    private static final int OPCAO_REMOVER = 2;
    private static final int OPCAO_LISTAR = 3;
    private static final int OPCAO_ATUALIZAR = 4;
    private static final int OPCAO_SAIR = 0;

    private final ProdutoService produtoService;
    private final InputReader input;

    public ConsoleMenu(ProdutoService produtoService, InputReader input) {
        this.produtoService = produtoService;
        this.input = input;
    }

    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = input.lerInteiro("Escolha uma opção: ");
            processarOpcao(opcao);
        } while (opcao != OPCAO_SAIR);
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("<Sistema de Produtos>");
        System.out.println(OPCAO_ADICIONAR + " - Adicionar produto");
        System.out.println(OPCAO_REMOVER + " - Remover produto");
        System.out.println(OPCAO_LISTAR + " - Listar todos os produtos");
        System.out.println(OPCAO_ATUALIZAR + " - Atualizar produto");
        System.out.println(OPCAO_SAIR + " - Sair");
    }

    private void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case OPCAO_ADICIONAR -> adicionarProduto();
                case OPCAO_REMOVER -> removerProduto();
                case OPCAO_LISTAR -> listarProdutos();
                case OPCAO_ATUALIZAR -> atualizarProduto();
                case OPCAO_SAIR -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void adicionarProduto() {
        int id = input.lerInteiro("Digite o ID do produto: ");
        String nome = input.lerTexto("Digite o nome do produto: ");
        double preco = input.lerDecimal("Digite o preço do produto: ");

        produtoService.adicionar(id, nome, preco);
        System.out.println("Produto adicionado com sucesso!");
    }

    private void removerProduto() {
        int id = input.lerInteiro("Digite o ID do produto que deseja remover: ");
        produtoService.remover(id);
        System.out.println("Produto removido com sucesso!");
    }

    private void listarProdutos() {
        List<Produto> produtos = produtoService.listar();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
            return;
        }

        System.out.println("=== Lista de Produtos ===");
        produtos.forEach(System.out::println);
    }

    private void atualizarProduto() {
        int id = input.lerInteiro("Digite o ID do produto que deseja atualizar: ");
        String novoNome = input.lerTexto("Digite o novo nome do produto: ");
        double novoPreco = input.lerDecimal("Digite o novo preço do produto: ");

        produtoService.atualizar(id, novoNome, novoPreco);
        System.out.println("Produto atualizado com sucesso!");
    }
}
