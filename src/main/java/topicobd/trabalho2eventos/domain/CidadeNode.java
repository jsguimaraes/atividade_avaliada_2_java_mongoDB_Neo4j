package topicobd.trabalho2eventos.domain;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import java.util.HashSet;
import java.util.Set;

@Node("Cidade")
public class CidadeNode {

    @Id
    private String nome;

    @Relationship(type = "ROTA_PARA", direction = Relationship.Direction.OUTGOING)
    private Set<CidadeNode> rotas = new HashSet<>();

    public CidadeNode() {}

    public CidadeNode(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Set<CidadeNode> getRotas() { return rotas; }
    
    public void adicionarRota(CidadeNode destino) {
        this.rotas.add(destino);
    }
}