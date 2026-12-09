package br.edu.utfpr.loja.repository;

import br.edu.utfpr.loja.domain.EstadoCatalogo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstadoCatalogoRepository extends MongoRepository<EstadoCatalogo, String> {
}
