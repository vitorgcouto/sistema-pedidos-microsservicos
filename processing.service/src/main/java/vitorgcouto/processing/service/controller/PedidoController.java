package vitorgcouto.processing.service.controller;

import org.springframework.web.bind.annotation.*;
import vitorgcouto.processing.service.dto.AtualizarPedidosRequest;
import vitorgcouto.processing.service.exception.PedidoNaoEncontradoException;
import vitorgcouto.processing.service.model.Pedido;
import vitorgcouto.processing.service.repository.PedidoRepository;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;

    public PedidoController(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @GetMapping
    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    @PatchMapping("/{id}/status")
    public Pedido atualizarStatus(@PathVariable String id, @RequestBody AtualizarPedidosRequest request) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException(id));

        pedido.setStatus(request.status());
        return pedidoRepository.save(pedido);
    }
}

