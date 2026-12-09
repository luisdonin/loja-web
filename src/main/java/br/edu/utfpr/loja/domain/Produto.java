package br.edu.utfpr.loja.domain;

public record Produto(String id, String nome, String urlImagem, double preco, int quantidadeEmEstoque) {

    public String descricao() {
        return nome;
    }

    public int estoque() {
        return quantidadeEmEstoque;
    }
}
