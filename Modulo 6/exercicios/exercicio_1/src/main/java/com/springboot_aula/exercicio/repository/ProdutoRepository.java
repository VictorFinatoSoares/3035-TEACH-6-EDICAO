package com.springboot_aula.exercicio.repository;

import com.springboot_aula.exercicio.model.Produto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProdutoRepository {
    private final Map<Long, Produto> produtos = new LinkedHashMap<>();
    private final AtomicLong proximoId = new AtomicLong(1);

    public synchronized List<Produto> listar() {
        return new ArrayList<>(produtos.values());
    }

    public synchronized Optional<Produto> buscarPorId(Long id) {
        return Optional.ofNullable(produtos.get(id));
    }

    public synchronized Produto salvar(String nome, java.math.BigDecimal preco) {
        Produto produto = new Produto(proximoId.getAndIncrement(), nome, preco);
        produtos.put(produto.getId(), produto);
        return produto;
    }

    public synchronized void excluir(Long id) {
        produtos.remove(id);
    }
}
