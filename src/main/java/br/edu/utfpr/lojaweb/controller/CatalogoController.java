package br.edu.utfpr.lojaweb.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
public class CatalogoController {

    private final RestTemplate restTemplate;

    @Value("${services.produtos.url}")
    private String produtosServiceUrl;

    public CatalogoController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<Map<String, Object>>> catalogo() {
        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                produtosServiceUrl + "/produtos",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Map<String, Object>>>() {});
        return ResponseEntity.ok(response.getBody());
    }
}