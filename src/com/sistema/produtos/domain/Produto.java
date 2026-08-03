package com.sistema.produtos.domain;

import java.util.Objects;

public class Produto {

    private final int id;
    private String nome;
    private double preco;

    public Produto(int id, String nome, double preco) {
        validarId(id);
        validarNome(nome);
        validarPreco(preco);
        this.id = id;
        this.nome = nome.trim();
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void atualizar(String nome, double preco) {
        validarNome(nome);
        validarPreco(preco);
        this.nome = nome.trim();
        this.preco = preco;
    }

    private static void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser um número positivo.");
        }
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
    }

    private static void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Produto produto)) {
            return false;
        }
        return id == produto.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Preço: R$ %.2f", id, nome, preco);
    }
}
