package vitorgcouto.print.service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import vitorgcouto.print.service.model.Pedido;

@Service
public class PedidoConsumer {

    @KafkaListener(topics = "pedidos")
    public void receber(Pedido pedido) {
        System.out.println("Novo pedido recebido: " + pedido);
    }
}
