package Nicolas.AttClienteProd.service;

import Nicolas.AttClienteProd.models.clienteModel;
import Nicolas.AttClienteProd.repository.clienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class clienteService {

    @Autowired
    private clienteRepository repository;

    // POST
    public clienteModel salvar(clienteModel cliente) {
        return repository.save(cliente);
    }

    // GET
    public List<clienteModel> listar() {
        return repository.findAll();
    }
}
