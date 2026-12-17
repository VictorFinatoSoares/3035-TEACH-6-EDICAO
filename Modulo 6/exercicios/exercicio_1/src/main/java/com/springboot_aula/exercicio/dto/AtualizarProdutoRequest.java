package com.springboot_aula.exercicio.dto;

import java.math.BigDecimal;

public record AtualizarProdutoRequest(String nome, BigDecimal preco) {
}
