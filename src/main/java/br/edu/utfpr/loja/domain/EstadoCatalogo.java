package br.edu.utfpr.loja.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "configuracoes_catalogo")
public record EstadoCatalogo(@Id String id) {
}
