package vitorgcouto.customer.service.controller;

import org.springframework.web.bind.annotation.*;
import vitorgcouto.customer.service.model.Cliente;
import vitorgcouto.customer.service.service.ClienteService;

import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente cadastrarCliente(@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }
    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable Long id){
        return clienteService.buscarPorId(id);
    }
    @GetMapping("/listar")
    public List<Cliente> listarTodos(){
        return clienteService.buscarTodos();
    }
}
