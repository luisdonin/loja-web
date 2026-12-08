package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Compra;
import br.edu.utfpr.loja.repository.CompraRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraRepository repository;

    public CompraController(CompraRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Compra> confirmar(@RequestBody Compra compra) {
        compra.setId(null);
        compra.setStatus("AGUARDANDO_PAGAMENTO");
        Compra salva = repository.save(compra);
        return ResponseEntity.accepted().body(salva);
    }
}
