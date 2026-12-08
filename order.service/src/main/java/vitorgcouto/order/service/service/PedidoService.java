package vitorgcouto.order.service.service;

import org.springframework.stereotype.Service;
import vitorgcouto.order.service.client.ClienteClient;
import vitorgcouto.order.service.client.ProdutoClient;
import vitorgcouto.order.service.dto.ClienteResponse;
import vitorgcouto.order.service.dto.Pedido;
import vitorgcouto.order.service.dto.PedidoRequest;
import vitorgcouto.order.service.dto.ProdutoResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PedidoService {

    private final ClienteClient clienteClient;
    private final ProdutoClient produtoClient;

    public PedidoService(ClienteClient clienteClient, ProdutoClient produtoClient) {
        this.clienteClient = clienteClient;
        this.produtoClient = produtoClient;
    }

    public Pedido criarPedido(PedidoRequest request){
        ClienteResponse cliente = clienteClient.buscarPorId(request.clienteId());
        ProdutoResponse produto = produtoClient.buscarPorId(request.produtoId());

        BigDecimal valorTotal = produto.preco().multiply(BigDecimal.valueOf(request.quantidade()));

        return new Pedido(
                UUID.randomUUID(),
                cliente.id(),
                cliente.nome(),
                produto.id(),
                produto.nome(),
                request.quantidade(),
                produto.preco(),
                valorTotal,
                "CRIADO",
                LocalDateTime.now()

        );
    }
}
