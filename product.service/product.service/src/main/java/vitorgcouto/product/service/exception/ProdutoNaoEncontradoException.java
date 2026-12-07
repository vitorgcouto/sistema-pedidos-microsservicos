package vitorgcouto.product.service.exception;

public class ProdutoNaoEncontradoException extends RuntimeException {
    public ProdutoNaoEncontradoException(Long id) {
        super("produto nao encontrado: " + id);
    }
}
