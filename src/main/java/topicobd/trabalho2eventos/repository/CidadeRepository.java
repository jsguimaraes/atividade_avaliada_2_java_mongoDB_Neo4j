package topicobd.trabalho2eventos.repository;

import topicobd.trabalho2eventos.domain.CidadeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CidadeRepository extends Neo4jRepository<CidadeNode, String> {

    @Query("MATCH (start:Cidade {nome: $nomeCidade})-[:ROTA_PARA*]->(end:Cidade) " +
           "WHERE start <> end " +
           "RETURN DISTINCT end")
    List<CidadeNode> encontrarCidadesAlcancaveis(@Param("nomeCidade") String nomeCidade);
}