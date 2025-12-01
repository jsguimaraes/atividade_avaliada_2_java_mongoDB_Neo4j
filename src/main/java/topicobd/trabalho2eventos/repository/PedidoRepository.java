package topicobd.trabalho2eventos.repository;

import topicobd.trabalho2eventos.domain.PedidoDoc;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface PedidoRepository extends MongoRepository<PedidoDoc, String> {
    Optional<PedidoDoc> findByCodigo(String codigo);
}