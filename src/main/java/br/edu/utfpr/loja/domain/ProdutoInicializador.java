package br.edu.utfpr.loja.domain;

import br.edu.utfpr.loja.repository.EstadoCatalogoRepository;
import br.edu.utfpr.loja.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProdutoInicializador implements CommandLineRunner {

    private static final String CATALOGO_INICIALIZADO = "produtos-inicializados";
    private final ProdutoRepository repository;
    private final EstadoCatalogoRepository estadoRepository;

    public ProdutoInicializador(ProdutoRepository repository, EstadoCatalogoRepository estadoRepository) {
        this.repository = repository;
        this.estadoRepository = estadoRepository;
    }

    @Override
    public void run(String... args) {
        if (estadoRepository.existsById(CATALOGO_INICIALIZADO)) {
            return;
        }
        if (repository.count() == 0) {
            repository.saveAll(List.of(
                    new Produto("prod-001", "Cafeteira Elétrica", "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085", 199.90, 15),
                    new Produto("prod-002", "Fones de Ouvido Bluetooth", "https://images.unsplash.com/photo-1505740420928-5e560c06d30e", 349.50, 30),
                    new Produto("prod-003", "Relógio de Pulso Clássico", "https://images.unsplash.com/photo-1523275335684-37898b6baf30", 459.00, 20),
                    new Produto("prod-004", "Luminária de Mesa LED", "https://images.unsplash.com/photo-1507473885765-e6ed057f782c", 89.90, 45),
                    new Produto("prod-005", "Notebook Gamer 16GB", "https://images.unsplash.com/photo-1517336714731-489689fd1ca8", 5499.99, 5),
                    new Produto("prod-006", "Mochila para Notebook", "https://images.pexels.com/photos/459799/pexels-photo-459799.jpeg", 129.90, 60),
                    new Produto("prod-007", "Teclado Mecânico RGB", "https://images.unsplash.com/photo-1587829741301-dc798b83add3", 320.00, 25),
                    new Produto("prod-008", "Câmera Compacta Digital", "https://images.unsplash.com/photo-1516035069371-29a1b244cc32", 2150.00, 12),
                    new Produto("prod-009", "Smartphone Tela AMOLED", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9", 2999.90, 8),
                    new Produto("prod-010", "Fita de Exercício / Banda Elástica", "https://images.unsplash.com/photo-1598289431512-b97b0917affc", 39.90, 100)
            ));
        }
        estadoRepository.save(new EstadoCatalogo(CATALOGO_INICIALIZADO));
    }
}
