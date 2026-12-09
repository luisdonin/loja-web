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
    private static final List<Produto> PRODUTOS = List.of(
            new Produto("prod-001", "Cafeteira Elétrica", "https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcTlGdNgZHcFsshfea6hhiUqPzLBfSubgfb0B8ZZh_squj2Sg1B0ymqovjckrPjNhfYz5LdrhGIA62bcvcSNFzCxLV4Oha_UFuOydPo2nDKvZsuHFQFk0foVumh0MkDFeNBUmhvFIMOXZA&usqp=CAc", 199.90, 15),
            new Produto("prod-002", "Fones de Ouvido Bluetooth", "https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcRbKLP9G4IVSkmgVq7iu9WSbkTEV6mLP-63V4sxPgLpAEtDOn1cmHQXrH1La20D6GZlzIlc7Hau8JFzkj4x_E-AgIEKK3t7d3YB_EBxjeNgUzBk_wsmLj5meQz2OoPy03iCCqv2jr88LcA&usqp=CAc", 349.50, 30),
            new Produto("prod-003", "Relógio de Pulso Clássico", "https://images.unsplash.com/photo-1523275335684-37898b6baf30", 459.00, 20),
            new Produto("prod-004", "Luminária de Mesa LED", "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcTkgj7R-Tz96jqX5ruJ6hWQBSK8rHuOcaIqp7jdNvTE2mrfO_8cum-sR3jOLSxHnKiJMKNBUNPhoO7uTCgH47xn7ihsdJ6ySBe62CgRtGnwIPedJ6rbcOE1&usqp=CAc", 89.90, 45),
            new Produto("prod-005", "Notebook Gamer 16GB", "https://images.unsplash.com/photo-1517336714731-489689fd1ca8", 5499.99, 5),
            new Produto("prod-006", "Mochila para Notebook", "https://images.pexels.com/photos/459799/pexels-photo-459799.jpeg", 129.90, 60),
            new Produto("prod-007", "Teclado Mecânico RGB", "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcTfMwe0W1blr29JgI077UlYgLBAAQ4V7Pe2LJRXsv9yA7sZ0sIx1fNBZVGgFtfhn-vs6HgugKaYS_MV765Z2mtrkX3O3uaxGe9-Ziujl8Q55HNH4ZW5mwlNv4qCZBagCmhJ2IDclDE&usqp=CAc", 320.00, 25),
            new Produto("prod-008", "Câmera Compacta Digital", "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcSPJ3gu_mK6vYpiwS20VOsQbVX2JRmZZ3AmJHSjPRTRv4a-ym1TMrD6HJ8iJULz_6jGr0wdAsOG_6RlWZ1rCkvyNFRJsNpStQ2essGpANdddIufFQ4CLSNalg", 2150.00, 12),
            new Produto("prod-009", "Smartphone Tela AMOLED", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9", 2999.90, 8),
            new Produto("prod-010", "Fita de Exercício / Banda Elástica", "https://encrypted-tbn2.gstatic.com/shopping?q=tbn:ANd9GcSa5JsYnU15FDdj0XAGRmeqFXTel8RiR4T76e_hVPzl9vtAZ3x-3yfh1KcpKiEAsyXPoEYxvX5YzpYq-ug8TuX1kIeFZco5jn8Z4MrSFa7LnJ3UrskA3mBXwBm-lZUn66mv-UrhuuOVobw&usqp=CAc", 39.90, 100)
    );

    public LojaController(ServicosExternos servicos) {
        this.servicos = servicos;
    }

    @GetMapping("/")
    public String catalogo(Model model) {
        model.addAttribute("produtos", PRODUTOS);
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
