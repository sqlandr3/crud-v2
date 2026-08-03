package com.sistema.produtos.repository;

import com.sistema.produtos.domain.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {

    void salvar(Produto produto);

    Optional<Produto> buscarPorId(int id);

    List<Produto> listarTodos();

    boolean removerPorId(int id);

    boolean existePorId(int id);
}
