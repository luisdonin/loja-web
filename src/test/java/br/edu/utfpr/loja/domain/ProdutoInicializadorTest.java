package br.edu.utfpr.loja.domain;

import br.edu.utfpr.loja.repository.EstadoCatalogoRepository;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProdutoInicializadorTest {

    @Test
    void carregaProdutosDoArquivoJsonQuandoCatalogoEstaVazio() {
        ProdutoRepository repository = mock(ProdutoRepository.class);
        EstadoCatalogoRepository estadoRepository = mock(EstadoCatalogoRepository.class);
        when(repository.count()).thenReturn(0L);
        when(estadoRepository.existsById("produtos-inicializados")).thenReturn(false);

        new ProdutoInicializador(repository, estadoRepository, new ObjectMapper()).run();

        ArgumentCaptor<Iterable<Produto>> captor = ArgumentCaptor.forClass(Iterable.class);
        verify(repository).saveAll(captor.capture());
        List<Produto> produtos = StreamSupport.stream(captor.getValue().spliterator(), false).toList();
        assertEquals(10, produtos.size());
        assertEquals("Cafeteira Elétrica", produtos.get(0).nome());
        assertEquals("prod-010", produtos.get(9).id());
        assertEquals(39.90, produtos.get(9).preco());
    }
}
