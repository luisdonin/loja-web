package br.edu.utfpr.loja.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "produtos")
public record Produto(@Id String id, String nome, String urlImagem, double preco, int quantidadeEmEstoque) {

    public String descricao() {
        return nome;
    }

    public int estoque() {
        return quantidadeEmEstoque;
    }
}
