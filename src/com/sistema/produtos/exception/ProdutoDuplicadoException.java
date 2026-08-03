package com.sistema.produtos.exception;

public class ProdutoDuplicadoException extends RuntimeException {

    public ProdutoDuplicadoException(int id) {
        super("Já existe um produto cadastrado com o ID " + id + ".");
    }
}
