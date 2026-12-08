package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Endereco;
import br.edu.utfpr.loja.domain.Produto;
import br.edu.utfpr.loja.integration.ServicosExternos;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class LojaController {

    private final ServicosExternos servicos;

    public LojaController(ServicosExternos servicos) {
        this.servicos = servicos;
    }

    @GetMapping("/")
    public String catalogo(Model model) {
        List<Produto> produtos = servicos.catalogo();
        model.addAttribute("produtos", produtos);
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
