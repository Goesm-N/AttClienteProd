package Nicolas.AttClienteProd.repository;

import Nicolas.AttClienteProd.models.clienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clienteRepository extends JpaRepository <clienteModel, Long> {
}
