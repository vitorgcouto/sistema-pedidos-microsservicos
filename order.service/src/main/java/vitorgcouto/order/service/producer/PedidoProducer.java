package vitorgcouto.order.service.producer;

import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import vitorgcouto.order.service.dto.Pedido;
import vitorgcouto.order.service.exception.PedidoNaoPublicadoException;

@Component
public class PedidoProducer {

    private static final String TOPICO = "pedidos";

    private final KafkaTemplate<String, Pedido> kafkaTemplate;

    public PedidoProducer(KafkaTemplate<String, Pedido> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publicar(Pedido pedido) {
        try{
        kafkaTemplate.send(TOPICO, pedido.id().toString(), pedido);
    }catch(KafkaException e){
        throw new PedidoNaoPublicadoException(pedido.id().toString(), e);
        }
    }
}
