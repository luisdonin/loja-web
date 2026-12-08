package br.edu.utfpr.lojaweb.controller;

import br.edu.utfpr.lojaweb.model.Endereco;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cep")
public class CepProxyController {

    private final RestTemplate restTemplate;

    @Value("${services.cep.url}")
    private String cepServiceUrl;

    public CepProxyController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<Endereco> consultar(@PathVariable String cep) {
        ResponseEntity<Endereco> response = restTemplate.getForEntity(cepServiceUrl + "/cep/" + cep, Endereco.class);
        return ResponseEntity.ok(response.getBody());
    }
}