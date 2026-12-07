package vitorgcouto.product.service.service;

import org.springframework.stereotype.Service;
import vitorgcouto.product.service.exception.ProdutoNaoEncontradoException;
import vitorgcouto.product.service.model.Produto;
import vitorgcouto.product.service.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    public Produto buscarPorId(Long id) {

        return produtoRepository.findById(id).orElseThrow(()-> new ProdutoNaoEncontradoException(id));
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }
}
