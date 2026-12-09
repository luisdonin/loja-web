package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Produto;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody ProdutoRequest request) {
        validarRequestPresente(request);
        Produto produto = request.toProduto(null);
        Produto salvo = repository.save(produto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.id())
                .toUri();
        return ResponseEntity.created(location).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable String id, @RequestBody ProdutoRequest request) {
        validarRequestPresente(request);
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(repository.save(request.toProduto(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void validarRequestPresente(ProdutoRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Informe os dados do produto.");
        }
    }

    public record ProdutoRequest(String nome, String urlImagem, Double preco, Integer quantidadeEmEstoque) {

        private Produto toProduto(String id) {
            if (nome == null || nome.isBlank() || nome.length() > 120) {
                throw new IllegalArgumentException("Informe um nome com até 120 caracteres.");
            }
            if (preco == null || !Double.isFinite(preco) || preco <= 0) {
                throw new IllegalArgumentException("O preço deve ser maior que zero.");
            }
            if (quantidadeEmEstoque == null || quantidadeEmEstoque < 0) {
                throw new IllegalArgumentException("O estoque deve ser zero ou maior.");
            }

            String imagem = urlImagem == null ? "" : urlImagem.trim();
            if (imagem.length() > 2048 || !imagem.isEmpty() && !urlHttpValida(imagem)) {
                throw new IllegalArgumentException("Informe uma URL de imagem HTTP ou HTTPS válida.");
            }

            return new Produto(id, nome.trim(), imagem, preco, quantidadeEmEstoque);
        }

        private boolean urlHttpValida(String value) {
            try {
                URI uri = new URI(value);
                return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                        && uri.getHost() != null;
            } catch (URISyntaxException e) {
                return false;
            }
        }
    }
}
