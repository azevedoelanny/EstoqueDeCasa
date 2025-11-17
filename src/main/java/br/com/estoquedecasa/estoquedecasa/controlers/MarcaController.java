package br.com.estoquedecasa.estoquedecasa.controlers;

import br.com.estoquedecasa.estoquedecasa.domain.Marca;
import br.com.estoquedecasa.estoquedecasa.services.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("marcas")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    @GetMapping
    public List<Marca> get() {
        return marcaService.buscarTodos();
    }
    @PostMapping
    public Marca salvar(@RequestBody Marca marca) {
            return marcaService.salvar(marca);
    }
}
