package br.com.estoquedecasa.estoquedecasa.repositories;

import br.com.estoquedecasa.estoquedecasa.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
