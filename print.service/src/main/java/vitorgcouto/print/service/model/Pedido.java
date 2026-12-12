package vitorgcouto.print.service.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Pedido(
        String id,
        Long clienteId,
        String nomeCliente,
        Long produtoId,
        String nomeProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal total,
        String status,
        LocalDateTime dataCriacao
) {}
