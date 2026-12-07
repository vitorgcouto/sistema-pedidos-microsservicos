package vitorgcouto.product.service.controller;

import org.springframework.web.bind.annotation.*;
import vitorgcouto.product.service.model.Produto;
import vitorgcouto.product.service.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;


    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public Produto cadastrarProduto(@RequestBody Produto produto){
        return produtoService.salvar(produto);
    }
    @GetMapping("/{id}")
    public Produto buscarProduto(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }
}
