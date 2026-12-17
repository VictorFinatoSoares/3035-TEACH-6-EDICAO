package com.springboot_aula.exercicio.dto;

import java.math.BigDecimal;

public record CriarProdutoRequest(String nome, BigDecimal preco) {
}
