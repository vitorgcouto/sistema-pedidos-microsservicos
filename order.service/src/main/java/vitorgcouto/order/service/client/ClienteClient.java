package vitorgcouto.order.service.client;

import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import vitorgcouto.order.service.dto.ClienteResponse;
import vitorgcouto.order.service.exception.ClienteIndisponivelException;
import vitorgcouto.order.service.exception.ClienteNaoEncontradoException;

@Component
public class ClienteClient {

    private final RestClient restClient;
    private final CircuitBreakerFactory circuitBreakerFactory;

    public ClienteClient(CircuitBreakerFactory circuitBreakerFactory) {
        this.restClient = RestClient.create("http://localhost:8082");
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public ClienteResponse buscarPorId(Long id){
        return circuitBreakerFactory.create("cliente").run(
                ()->restClient.get()
                .uri("/clientes/{id}", id)
                .retrieve()
                .onStatus(status -> status.value() == 404,
                        (request, response) -> {
                            throw new ClienteNaoEncontradoException(id);
                        })
                .body(ClienteResponse.class),
                ex -> {
                    if (ex instanceof ClienteNaoEncontradoException naoEncontrado) {
                        throw naoEncontrado ;
                    }
                    throw new ClienteIndisponivelException();
                });
    }
}
