package topicobd.trabalho2eventos.service;

import topicobd.trabalho2eventos.domain.PedidoDoc;
import topicobd.trabalho2eventos.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public PedidoDoc salvarPedido(PedidoDoc pedido) {
        Optional<PedidoDoc> existente = repository.findByCodigo(pedido.getCodigo());
        
        if (existente.isPresent()) {
            throw new RuntimeException("Erro: Já existe um pedido com o código " + pedido.getCodigo());
        }

        pedido.setDataCriacao(LocalDateTime.now());
        
        return repository.save(pedido);
    }
}