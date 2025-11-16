package br.com.estoquedecasa.estoquedecasa.services;

import br.com.estoquedecasa.estoquedecasa.domain.Produto;
import br.com.estoquedecasa.estoquedecasa.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto salvar(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> buscarTodos() {
       return  produtoRepository.findAll();
    }
}
