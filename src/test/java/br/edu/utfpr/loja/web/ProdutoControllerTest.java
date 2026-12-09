package br.edu.utfpr.loja.web;

import br.edu.utfpr.loja.domain.Produto;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProdutoController.class)
@Import(GlobalExceptionHandler.class)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoRepository repository;

    @Test
    void listaProdutos() throws Exception {
        when(repository.findAll()).thenReturn(List.of(produto("prod-001")));

        mockMvc.perform(get("/api/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("prod-001"))
                .andExpect(jsonPath("$[0].nome").value("Cafeteira"));
    }

    @Test
    void consultaProdutoPorId() throws Exception {
        when(repository.findById("prod-001")).thenReturn(Optional.of(produto("prod-001")));

        mockMvc.perform(get("/api/produtos/prod-001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.preco").value(199.9));
    }

    @Test
    void retornaNotFoundParaProdutoInexistente() throws Exception {
        when(repository.findById("ausente")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/produtos/ausente"))
                .andExpect(status().isNotFound());
    }

    @Test
    void criaProduto() throws Exception {
        when(repository.save(any(Produto.class))).thenAnswer(invocation -> {
            Produto recebido = invocation.getArgument(0);
            return new Produto("prod-novo", recebido.nome(), recebido.urlImagem(),
                    recebido.preco(), recebido.quantidadeEmEstoque());
        });

        mockMvc.perform(post("/api/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Produto novo","urlImagem":"","preco":25.5,"quantidadeEmEstoque":4}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/produtos/prod-novo"))
                .andExpect(jsonPath("$.id").value("prod-novo"));
    }

    @Test
    void atualizaProdutoExistente() throws Exception {
        when(repository.existsById("prod-001")).thenReturn(true);
        when(repository.save(any(Produto.class))).thenAnswer(invocation -> invocation.getArgument(0));

        mockMvc.perform(put("/api/produtos/prod-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Nome atualizado","urlImagem":"","preco":75,"quantidadeEmEstoque":2}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("prod-001"))
                .andExpect(jsonPath("$.nome").value("Nome atualizado"));
    }

    @Test
    void naoAtualizaProdutoInexistente() throws Exception {
        when(repository.existsById("ausente")).thenReturn(false);

        mockMvc.perform(put("/api/produtos/ausente")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Produto","urlImagem":"","preco":75,"quantidadeEmEstoque":2}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void excluiProdutoExistente() throws Exception {
        when(repository.existsById("prod-001")).thenReturn(true);

        mockMvc.perform(delete("/api/produtos/prod-001"))
                .andExpect(status().isNoContent());

        verify(repository).deleteById("prod-001");
    }

    @Test
    void rejeitaProdutoComUrlDeImagemInvalida() throws Exception {
        mockMvc.perform(post("/api/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nome":"Produto","urlImagem":"javascript:alert(1)","preco":75,"quantidadeEmEstoque":2}
                                """))
                .andExpect(status().isBadRequest());
    }

    private Produto produto(String id) {
        return new Produto(id, "Cafeteira", "https://example.com/image.jpg", 199.90, 15);
    }
}
