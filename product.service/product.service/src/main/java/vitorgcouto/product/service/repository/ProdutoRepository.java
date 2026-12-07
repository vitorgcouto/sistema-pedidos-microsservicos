package vitorgcouto.product.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vitorgcouto.product.service.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
