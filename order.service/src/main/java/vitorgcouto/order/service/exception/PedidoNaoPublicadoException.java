package vitorgcouto.order.service.exception;

public class PedidoNaoPublicadoException extends RuntimeException {
    public PedidoNaoPublicadoException(String id, Throwable causa) {
        super("Não foi possível publicar o pedido com id " + id + " no momento", causa);
    }
}
