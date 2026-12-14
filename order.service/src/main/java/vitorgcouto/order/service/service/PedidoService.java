package vitorgcouto.order.service.service;

import org.springframework.stereotype.Service;
import vitorgcouto.order.service.client.ClienteClient;
import vitorgcouto.order.service.client.ProdutoClient;
import vitorgcouto.order.service.dto.ClienteResponse;
import vitorgcouto.order.service.dto.Pedido;
import vitorgcouto.order.service.dto.PedidoRequest;
import vitorgcouto.order.service.dto.ProdutoResponse;
import vitorgcouto.order.service.exception.PedidoInvalidoException;
import vitorgcouto.order.service.exception.ProdutoIndisponivelException;
import vitorgcouto.order.service.producer.PedidoProducer;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PedidoService {

    private final ClienteClient clienteClient;
    private final ProdutoClient produtoClient;
    private final PedidoProducer pedidoProducer;

    public PedidoService(ClienteClient clienteClient, ProdutoClient produtoClient,  PedidoProducer pedidoProducer) {
        this.clienteClient = clienteClient;
        this.produtoClient = produtoClient;
        this.pedidoProducer = pedidoProducer;
    }

    public Pedido criarPedido(PedidoRequest request){
        if (request.quantidade() == null || request.quantidade() <= 0) {
            throw new PedidoInvalidoException("A quantidade deve ser maior que zero.");
        }

        ClienteResponse cliente = clienteClient.buscarPorId(request.clienteId());
        ProdutoResponse produto = produtoClient.buscarPorId(request.produtoId());

        BigDecimal valorTotal = produto.preco().multiply(BigDecimal.valueOf(request.quantidade()));

        Pedido pedido = new Pedido(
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
        pedidoProducer.publicar(pedido);
        return pedido;
    }
}
