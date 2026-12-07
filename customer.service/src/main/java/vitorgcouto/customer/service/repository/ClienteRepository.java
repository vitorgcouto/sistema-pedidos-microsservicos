package vitorgcouto.customer.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vitorgcouto.customer.service.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
