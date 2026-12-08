package vitorgcouto.order.service.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vitorgcouto.order.service.dto.Pedido;
import vitorgcouto.order.service.dto.PedidoRequest;
import vitorgcouto.order.service.service.PedidoService;

@RestController
@RequestMapping("/orders")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }
    @PostMapping
    public Pedido criarPedido(@RequestBody PedidoRequest pedidoRequest) {
        return pedidoService.criarPedido(pedidoRequest);
    }
}
