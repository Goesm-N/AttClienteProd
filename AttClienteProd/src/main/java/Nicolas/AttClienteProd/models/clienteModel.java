package Nicolas.AttClienteProd.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class clienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<produtoModel> produtos;

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<produtoModel> getProducts() {
        return produtos;
    }

    public void setProducts(List<produtoModel> products) {
        this.produtos = products;
    }
}