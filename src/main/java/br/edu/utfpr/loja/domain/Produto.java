package br.edu.utfpr.loja.domain;

public record Produto(Long id, String nome, String descricao, double preco, int estoque) {
}
