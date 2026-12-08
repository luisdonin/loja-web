package br.edu.utfpr.loja.integration;

import br.edu.utfpr.loja.domain.Endereco;
import br.edu.utfpr.loja.domain.Produto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ServicosExternos {

    private final RestClient produtosClient;
    private final RestClient cepClient;

    public ServicosExternos(@Value("${loja.produtos-url:http://localhost:8083}") String produtosUrl,
                            @Value("${loja.cep-url:http://localhost:8082}") String cepUrl) {
        this.produtosClient = RestClient.create(produtosUrl);
        this.cepClient = RestClient.create(cepUrl);
    }

    public List<Produto> catalogo() {
        return produtosClient.get()
                .uri("/produtos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Produto>>() {
                });
    }

    public Endereco enderecoPorCep(String cep) {
        return cepClient.get()
                .uri("/cep/{cep}", cep)
                .retrieve()
                .body(Endereco.class);
    }
}
