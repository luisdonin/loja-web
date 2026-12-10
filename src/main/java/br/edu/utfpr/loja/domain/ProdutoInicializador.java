package br.edu.utfpr.loja.domain;

import br.edu.utfpr.loja.repository.EstadoCatalogoRepository;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class ProdutoInicializador implements CommandLineRunner {

    private static final String CATALOGO_INICIALIZADO = "produtos-inicializados";
    private final ProdutoRepository repository;
    private final EstadoCatalogoRepository estadoRepository;
    private final ObjectMapper objectMapper;

    public ProdutoInicializador(ProdutoRepository repository, EstadoCatalogoRepository estadoRepository,
                                ObjectMapper objectMapper) {
        this.repository = repository;
        this.estadoRepository = estadoRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) {
        if (estadoRepository.existsById(CATALOGO_INICIALIZADO)) {
            return;
        }
        if (repository.count() == 0) {
            try (var input = new ClassPathResource("produtos.json").getInputStream()) {
                List<Produto> produtos = objectMapper.readValue(
                        input,
                        new TypeReference<>() {
                        });
                repository.saveAll(produtos);
            } catch (IOException e) {
                throw new IllegalStateException("Não foi possível carregar produtos.json.", e);
            }
        }
        estadoRepository.save(new EstadoCatalogo(CATALOGO_INICIALIZADO));
    }
}
