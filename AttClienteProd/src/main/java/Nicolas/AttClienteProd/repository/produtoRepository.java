package Nicolas.AttClienteProd.repository;

import Nicolas.AttClienteProd.models.produtoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface produtoRepository extends JpaRepository <produtoModel, Long> {
}
