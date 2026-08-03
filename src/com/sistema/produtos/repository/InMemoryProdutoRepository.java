package com.sistema.produtos.repository;

import com.sistema.produtos.domain.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Persistência em memória. Pode ser trocada por outra implementação sem alterar o Service.
 */
public class InMemoryProdutoRepository implements ProdutoRepository {

    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();

    @Override
    public void salvar(Produto produto) {
        produtos.put(produto.getId(), produto);
    }

    @Override
    public Optional<Produto> buscarPorId(int id) {
        return Optional.ofNullable(produtos.get(id));
    }

    @Override
    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(produtos.values()));
    }

    @Override
    public boolean removerPorId(int id) {
        return produtos.remove(id) != null;
    }

    @Override
    public boolean existePorId(int id) {
        return produtos.containsKey(id);
    }
}
