package Nicolas.AttClienteProd.controller;

import Nicolas.AttClienteProd.models.clienteModel;
import Nicolas.AttClienteProd.service.clienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class clienteController {

    @Autowired
    private clienteService service;

    // POST
    @PostMapping
    public clienteModel salvar(@RequestBody clienteModel cliente) {
        return service.salvar(cliente);
    }

    // GET
    @GetMapping
    public List<clienteModel> listar() {
        return service.listar();
    }
}
