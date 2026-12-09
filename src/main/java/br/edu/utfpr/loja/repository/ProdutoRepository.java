package br.edu.utfpr.loja.repository;

import br.edu.utfpr.loja.domain.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProdutoRepository extends MongoRepository<Produto, String> {
}
