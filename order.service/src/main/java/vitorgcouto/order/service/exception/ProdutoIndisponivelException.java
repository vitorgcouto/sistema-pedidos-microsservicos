package vitorgcouto.order.service.exception;

public class ProdutoIndisponivelException extends RuntimeException {
    public ProdutoIndisponivelException() {
        super("Serviço de produtos indisponível no momento");
    }
}
