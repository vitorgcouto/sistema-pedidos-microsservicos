package vitorgcouto.processing.service.exception;

public class PedidoNaoEncontradoException extends RuntimeException {
    public PedidoNaoEncontradoException(String id) {
        super("Pedido não encontrado: " + id);
    }
}
