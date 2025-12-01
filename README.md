# Trabalho 2: Persistência Poliglota (MongoDB + Neo4j)

1. **MongoDB:** Para armazenamento de documentos de pedidos (com validação de duplicidade e data automática).
2. **Neo4j:** Para gestão de malha logística e rotas entre cidades (com consultas de alcance de grafo).

---

## 1. Configuração e Execução

### Passo 1: Infraestrutura (Docker)

Certifique-se de que o Docker Desktop está rodando e execute o comando para subir os bancos de dados (Mongo, Neo4j e Postgres):

```bash
docker-compose up -d

### Passo 2: Iniciar a Aplicação
No terminal, execute o comando abaixo para limpar e rodar a aplicação:

```bash
.\mvnw clean spring-boot:run

---

Sistema de Entregas (MongoDB)

Testes:
- Cria um novo pedido. O sistema deve preencher a data automaticamente
Método: POST
URL: http://localhost:8081/api/pedidos
Body (JSON):
{
    "codigo": "PED-2024-TESTE",
    "cliente": "Empresa Logística SA",
    "valor": 500.00,
    "status": "CRIADO"
}


- Testar Duplicidade (Erro)
Ação: Clique em Send novamente.
Resultado Esperado (400 Bad Request): O sistema deve retornar a mensagem: "Erro: Já existe um pedido com o código PED-2024-TESTE"


Malha Logística (Neo4j)
Testes:

- Criar a Malha (Rotas)
Rota 1: Rio Grande para Pelotas
Método: POST
URL: http://localhost:8081/api/logistica/rotas?origem=Rio Grande&destino=Pelotas

Rota 2: Pelotas para Porto Alegre
Método: POST
URL: http://localhost:8081/api/logistica/rotas?origem=Pelotas&destino=Porto Alegre

Rota 3: Porto Alegre para Caxias do sul
Método: POST
URL: http://localhost:8081/api/logistica/rotas?origem=Porto Alegre&destino=Caxias do sul

- Consultar Alcance (Cypher)
Método: GET
URL: http://localhost:8081/api/logistica/alcancaveis?origem=Rio Grande
