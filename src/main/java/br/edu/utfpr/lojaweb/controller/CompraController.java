package br.edu.utfpr.lojaweb.controller;

import br.edu.utfpr.lojaweb.model.Compra;
import br.edu.utfpr.lojaweb.repository.CompraRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraRepository compraRepository;

    public CompraController(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    @PostMapping
    public ResponseEntity<Compra> confirmar(@RequestBody Compra compra) {
        compra.setStatus("AGUARDANDO_PAGAMENTO");
        Compra salva = compraRepository.save(compra);
        return ResponseEntity.ok(salva);
    }

    @GetMapping
    public ResponseEntity<List<Compra>> listar() {
        return ResponseEntity.ok(compraRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compra> status(@PathVariable String id) {
        return compraRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}