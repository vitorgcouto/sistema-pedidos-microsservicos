package vitorgcouto.processing.service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import vitorgcouto.processing.service.model.Pedido;

public interface PedidoRepository extends MongoRepository<Pedido, String> {
}
