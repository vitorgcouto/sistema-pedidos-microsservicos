package vitorgcouto.processing.service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import vitorgcouto.processing.service.model.Pedido;
import vitorgcouto.processing.service.repository.PedidoRepository;

@Service
public class PedidoConsumer {
    private final PedidoRepository pedidoRepository;

    public PedidoConsumer(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @KafkaListener(topics = "pedidos")
    public void receber(Pedido pedido) {
        pedidoRepository.save(pedido);
    }
}
