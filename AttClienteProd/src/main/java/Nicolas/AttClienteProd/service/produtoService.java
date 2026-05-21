package Nicolas.AttClienteProd.service;

import Nicolas.AttClienteProd.models.produtoModel;
import Nicolas.AttClienteProd.repository.produtoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class produtoService {

    @Autowired
    private produtoRepository repository;

    // POST
    public produtoModel salvar(produtoModel produto) {
        return repository.save(produto);
    }

    // GET
    public List<produtoModel> listar() {
        return repository.findAll();
    }
}
