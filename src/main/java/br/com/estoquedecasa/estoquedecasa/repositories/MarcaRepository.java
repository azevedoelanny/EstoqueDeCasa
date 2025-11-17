package br.com.estoquedecasa.estoquedecasa.repositories;

import br.com.estoquedecasa.estoquedecasa.domain.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}