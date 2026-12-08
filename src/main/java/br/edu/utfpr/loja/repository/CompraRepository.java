package br.edu.utfpr.loja.repository;

import br.edu.utfpr.loja.domain.Compra;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CompraRepository extends MongoRepository<Compra, String> {
}
