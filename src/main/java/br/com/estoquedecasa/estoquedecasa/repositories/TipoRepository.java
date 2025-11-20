package br.com.estoquedecasa.estoquedecasa.repositories;

import br.com.estoquedecasa.estoquedecasa.domain.TipoProduto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface TipoRepository extends JpaRepository<TipoProduto, Long> {
}