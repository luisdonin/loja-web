package br.edu.utfpr.lojaweb.repository;

import br.edu.utfpr.lojaweb.model.Compra;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CompraRepository extends MongoRepository<Compra, String> {
}