package vitorgcouto.order.service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record Pedido(
        UUID id,
        Long clienteId,
        String nomeCliente,
        Long produtoId,
        String nomeProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal total,
        String status,
        LocalDateTime dataCriacao
) {
}
