package br.com.estoquedecasa.estoquedecasa.controlers;

import br.com.estoquedecasa.estoquedecasa.domain.Produto;
import br.com.estoquedecasa.estoquedecasa.domain.TipoProduto;
import br.com.estoquedecasa.estoquedecasa.services.TipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tipos")
public class TipoController {

    @Autowired
    private TipoService tipoService;

    @GetMapping
    public List<TipoProduto> get() {
        return tipoService.buscarTodos();
    }
    @PostMapping
    public TipoProduto salvar(@RequestBody TipoProduto tipoProduto){
        return tipoService.salvar(tipoProduto);
    }
}