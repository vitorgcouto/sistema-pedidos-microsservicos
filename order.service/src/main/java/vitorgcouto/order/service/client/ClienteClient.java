package vitorgcouto.order.service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import vitorgcouto.order.service.dto.ClienteResponse;
import vitorgcouto.order.service.exception.ClienteNaoEncontradoException;

@Component
public class ClienteClient {

    private final RestClient restClient;

    public ClienteClient(){
        this.restClient = RestClient.create("http://localhost:8082");
    }

    public ClienteResponse buscarPorId(Long id){
        return restClient.get()
                .uri("/clientes/{id}", id)
                .retrieve()
                .onStatus(status -> status.value() == 404,
                        ((request, response) -> {
                            throw new ClienteNaoEncontradoException(id);
                        }))
                .body(ClienteResponse.class);
    }
}
