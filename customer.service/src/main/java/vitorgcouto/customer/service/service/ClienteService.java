package vitorgcouto.customer.service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import vitorgcouto.customer.service.exception.ClienteNaoEncontradoException;
import vitorgcouto.customer.service.model.Cliente;
import vitorgcouto.customer.service.repository.ClienteRepository;

import java.util.List;


@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new ClienteNaoEncontradoException(id));
    }
    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }
    public List<Cliente> buscarTodos(){
        return clienteRepository.findAll();
    }
}
