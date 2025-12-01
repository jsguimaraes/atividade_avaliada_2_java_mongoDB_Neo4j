package topicobd.trabalho2eventos.service;

import topicobd.trabalho2eventos.domain.CidadeNode;
import topicobd.trabalho2eventos.repository.CidadeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LogisticaService {

    private final CidadeRepository repository;

    public LogisticaService(CidadeRepository repository) {
        this.repository = repository;
    }

    public void criarRota(String nomeOrigem, String nomeDestino) {
        CidadeNode origem = repository.findById(nomeOrigem).orElse(new CidadeNode(nomeOrigem));
        CidadeNode destino = repository.findById(nomeDestino).orElse(new CidadeNode(nomeDestino));

        origem.adicionarRota(destino);
        
        repository.save(origem);
    }

    public List<CidadeNode> buscarAlcancaveis(String cidadeOrigem) {
        return repository.encontrarCidadesAlcancaveis(cidadeOrigem);
    }
}