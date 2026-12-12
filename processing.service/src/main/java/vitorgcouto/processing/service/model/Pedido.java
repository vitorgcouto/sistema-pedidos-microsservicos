package vitorgcouto.processing.service.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "pedidos")
@Getter
@Setter
@NoArgsConstructor
public class Pedido {

    @Id
    private String id;
    private Long clienteId;
    private String nomeCliente;
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal total;
    private String status;
    private LocalDateTime dataCriacao;

}
