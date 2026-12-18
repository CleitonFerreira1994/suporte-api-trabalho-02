cat << 'EOF' > README.md
# API de Chamados — Trabalho 02 (`suporte-api-trabalho-02`)

API REST desenvolvida em Java com Spring Boot para gerenciamento de chamados, com persistência em PostgreSQL via Spring Data JPA e validação de dados.

## Stack e arquitetura

* **Linguagem / Framework:** Java, Spring Boot 4.1.2
* **Persistência:** Spring Data JPA, PostgreSQL (`chamados-pg`, porta `5432`)
* **Validação:** Jakarta Bean Validation
* **Estrutura principal:**
  * `Chamado` (entidade) e enums `Status` / `Prioridade`
  * DTOs para entrada/saída
  * `ChamadoRepository`
  * `DataInitializer` (carga inicial segura de dados)
  * Controller REST na porta `8080`

## Endpoints (CRUD)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `GET` | `/chamados` | Lista chamados |
| `GET` | `/chamados/{id}` | Busca chamado por ID |
| `POST` | `/chamados` | Cria um novo chamado |
| `PUT` | `/chamados/{id}` | Atualiza um chamado existente |
| `DELETE` | `/chamados/{id}` | Remove um chamado |

## Como executar (Codespaces + PostgreSQL)

1. Suba ou garanta o contêiner PostgreSQL ativo em `localhost:5432` (ex.: `chamados-pg`).
2. Configure as variáveis/propriedades de conexão (`spring.datasource.*`) no ambiente.
3. Inicie a aplicação na porta `8080`:

```bash
./mvnw spring-boot:run

Testes e evidências
Requisições de exemplo: testes.http
Prints e registros de execução (incluindo persistência após reinício): docs/evidencias/
EOF

git add README.md && git commit -m "docs: atualiza README" && git push -u origin main