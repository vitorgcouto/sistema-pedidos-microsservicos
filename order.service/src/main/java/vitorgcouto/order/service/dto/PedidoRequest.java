package vitorgcouto.order.service.dto;

public record PedidoRequest (Long clienteId, Long produtoId, Integer quantidade) {
}
