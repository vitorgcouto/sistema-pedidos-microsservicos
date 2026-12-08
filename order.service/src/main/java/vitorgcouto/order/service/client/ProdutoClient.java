package vitorgcouto.order.service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import vitorgcouto.order.service.dto.ProdutoResponse;
import vitorgcouto.order.service.exception.ClienteNaoEncontradoException;
import vitorgcouto.order.service.exception.ProdutoNaoEncontradoException;

@Component
public class ProdutoClient {
    private final RestClient restClient;

    public ProdutoClient(){
        this.restClient = RestClient.create("http://localhost:8081");
    }

    public ProdutoResponse buscarPorId(Long id){
        return restClient.get()
                .uri("/produtos/{id}", id)
                .retrieve()
                .onStatus(status -> status.value() == 404,
                        ((request, response) -> {
                            throw new ProdutoNaoEncontradoException(id);
                        }))
                .body(ProdutoResponse.class);
    }
}
