package com.springboot_aula.exercicio.service;

import com.springboot_aula.exercicio.dto.AtualizarProdutoRequest;
import com.springboot_aula.exercicio.dto.CriarProdutoRequest;
import com.springboot_aula.exercicio.dto.ProdutoResponse;
import com.springboot_aula.exercicio.model.Produto;
import com.springboot_aula.exercicio.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<ProdutoResponse> listar() {
        return repository.listar().stream().map(this::paraResponse).toList();
    }

    public ProdutoResponse buscarPorId(Long id) {
        return paraResponse(buscarProduto(id));
    }

    public ProdutoResponse criar(CriarProdutoRequest request) {
        validarNome(request.nome());
        validarPreco(request.preco());
        return paraResponse(repository.salvar(request.nome().trim(), request.preco()));
    }

    public ProdutoResponse atualizarParcialmente(Long id, AtualizarProdutoRequest request) {
        Produto produto = buscarProduto(id);
        if (request.nome() == null && request.preco() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Informe ao menos o nome ou o preco para atualizar.");
        }
        if (request.nome() != null) {
            validarNome(request.nome());
            produto.setNome(request.nome().trim());
        }
        if (request.preco() != null) {
            validarPreco(request.preco());
            produto.setPreco(request.preco());
        }
        return paraResponse(produto);
    }

    public void excluir(Long id) {
        buscarProduto(id);
        repository.excluir(id);
    }

    private Produto buscarProduto(Long id) {
        return repository.buscarPorId(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado."));
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O nome e obrigatorio.");
        }
    }

    private void validarPreco(BigDecimal preco) {
        if (preco == null || preco.signum() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O preco e obrigatorio e nao pode ser negativo.");
        }
    }

    private ProdutoResponse paraResponse(Produto produto) {
        return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getPreco());
    }
}
