package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Produto;
import br.edu.utfpr.loja.integration.ServicosExternos;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LojaController.class)
@Import(ServicosExternos.class)
class LojaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoRepository repository;

    @Test
    void exibeProdutosEFormularioDeGerenciamento() throws Exception {
        when(repository.findAll()).thenReturn(List.of(
                new Produto("prod-001", "Cafeteira", "https://example.com/image.jpg", 199.90, 15)));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Cafeteira")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Editar")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("/api/produtos")));
    }

    @Test
    void exibeEstadoVazioDoCatalogo() throws Exception {
        when(repository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Nenhum produto cadastrado")));
    }
}
