package br.edu.utfpr.loja.integration;

import br.edu.utfpr.loja.domain.Endereco;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ServicosExternos {

    private final RestClient cepClient;

    public ServicosExternos(@Value("${loja.cep-url:http://localhost:8082}") String cepUrl) {
        this.cepClient = RestClient.create(cepUrl);
    }

    public Endereco enderecoPorCep(String cep) {
        return cepClient.get()
                .uri("/cep/{cep}", cep)
                .retrieve()
                .body(Endereco.class);
    }
}
