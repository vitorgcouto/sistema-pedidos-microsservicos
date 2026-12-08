package vitorgcouto.order.service.client;

import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import vitorgcouto.order.service.dto.ProdutoResponse;
import vitorgcouto.order.service.exception.ProdutoIndisponivelException;
import vitorgcouto.order.service.exception.ProdutoNaoEncontradoException;

@Component
public class ProdutoClient {
    private final RestClient restClient;
    private final CircuitBreakerFactory circuitBreakerFactory;

    public ProdutoClient(CircuitBreakerFactory circuitBreakerFactory) {
        this.restClient = RestClient.create("http://localhost:8081");
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public ProdutoResponse buscarPorId(Long id){
        return circuitBreakerFactory.create("produto").run(
                ()->  restClient.get()
                .uri("/produtos/{id}", id)
                .retrieve()
                .onStatus(status -> status.value() == 404,
                        (request, response) -> {
                            throw new ProdutoNaoEncontradoException(id);
                        })
                .body(ProdutoResponse.class),
        ex -> {
            if (ex instanceof ProdutoNaoEncontradoException naoEncontrado){
                throw naoEncontrado;
            }
            throw new ProdutoIndisponivelException();
        });
    }
}
