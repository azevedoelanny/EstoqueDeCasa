package br.com.estoquedecasa.estoquedecasa.controlers;

import br.com.estoquedecasa.estoquedecasa.domain.Produto;
import br.com.estoquedecasa.estoquedecasa.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<Produto> get() {
      return produtoService.buscarTodos();
    }
    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        return produtoService.salvar(produto);
    }
}
