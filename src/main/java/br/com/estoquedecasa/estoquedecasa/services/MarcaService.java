package br.com.estoquedecasa.estoquedecasa.services;

import br.com.estoquedecasa.estoquedecasa.domain.Marca;
import br.com.estoquedecasa.estoquedecasa.repositories.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository marcaRepository;

    public Marca salvar(Marca marca) {
        return marcaRepository.save(marca);
    }

    public List<Marca> buscarTodos() {
        return marcaRepository.findAll();
    }
}