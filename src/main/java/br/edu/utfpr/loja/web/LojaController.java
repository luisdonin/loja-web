package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Endereco;
import br.edu.utfpr.loja.integration.ServicosExternos;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class LojaController {

    private final ServicosExternos servicos;
    private final ProdutoRepository produtos;

    public LojaController(ServicosExternos servicos, ProdutoRepository produtos) {
        this.servicos = servicos;
        this.produtos = produtos;
    }

    @GetMapping("/")
    public String catalogo(Model model) {
        model.addAttribute("produtos", produtos.findAll());
        return "catalogo";
    }

    @GetMapping("/cep/{cep}")
    public ResponseEntity<Endereco> endereco(@PathVariable String cep) {
        Endereco endereco = servicos.enderecoPorCep(cep);
        if (endereco == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(endereco);
    }
}
