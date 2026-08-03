package com.sistema.produtos.service;

import com.sistema.produtos.domain.Produto;
import com.sistema.produtos.exception.ProdutoDuplicadoException;
import com.sistema.produtos.exception.ProdutoNaoEncontradoException;
import com.sistema.produtos.repository.ProdutoRepository;

import java.util.List;

public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto adicionar(int id, String nome, double preco) {
        if (repository.existePorId(id)) {
            throw new ProdutoDuplicadoException(id);
        }
        Produto produto = new Produto(id, nome, preco);
        repository.salvar(produto);
        return produto;
    }

    public void remover(int id) {
        if (!repository.removerPorId(id)) {
            throw new ProdutoNaoEncontradoException(id);
        }
    }

    public List<Produto> listar() {
        return repository.listarTodos();
    }

    public Produto atualizar(int id, String novoNome, double novoPreco) {
        Produto produto = repository.buscarPorId(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        produto.atualizar(novoNome, novoPreco);
        repository.salvar(produto);
        return produto;
    }

    public Produto buscarPorId(int id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }
}