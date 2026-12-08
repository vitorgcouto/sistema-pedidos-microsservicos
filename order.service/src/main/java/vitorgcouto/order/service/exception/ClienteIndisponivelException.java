package vitorgcouto.order.service.exception;

public class ClienteIndisponivelException extends RuntimeException {
    public ClienteIndisponivelException() {
        super("Serviço de clientes indisponível no momento");
    }
}
