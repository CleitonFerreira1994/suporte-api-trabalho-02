# API de Chamados — Trabalho 02 (`suporte-api-trabalho-02`)

Evolução da API REST de chamados de suporte técnico desenvolvida no Trabalho 01, agora com persistência permanente em **PostgreSQL** via **Spring Data JPA**, operações CRUD completas (`GET`, `POST`, `PUT`, `DELETE`), **DTOs** e tratamento explícito de códigos HTTP.

## Tecnologias e arquitetura

* **Linguagem / Framework:** Java, Spring Boot 4.1.2
* **Persistência:** Spring Data JPA, PostgreSQL (`chamados-pg`, porta `5432`)
* **Validação:** Jakarta Bean Validation
* **Formato de troca:** JSON
* **Estrutura principal:**
  * Entidade JPA `Chamado` (`id`, `titulo`, `solicitante`, `setor`, `prioridade`, `status`)
  * Enums `Status` e `Prioridade`
  * DTOs de entrada (cadastro/atualização) e de saída (resposta)
  * `ChamadoRepository` (`JpaRepository`)
  * `DataInitializer` (carga inicial com pelo menos 10 chamados fictícios, de forma idempotente)
  * Controller REST na porta `8080`

## Endpoints e contratos HTTP

| Método | Rota | Descrição | Status esperado |
| :--- | :--- | :--- | :--- |
| `GET` | `/chamados` | Lista todos os chamados | `200` |
| `GET` | `/chamados/{id}` | Consulta chamado por ID | `200` / `404` |
| `GET` | `/chamados/setor?nome=financeiro` | Filtra chamados por setor | `200` |
| `GET` | `/chamados/prioridade?nivel=alta` | Filtra chamados por prioridade | `200` |
| `GET` | `/chamados/busca?texto=impressora` | Busca chamados pelo título | `200` |
| `GET` | `/chamados/criticos` | Lista chamados críticos | `200` |
| `GET` | `/chamados/resumo` | Retorna quantidades por status | `200` |
| `POST` | `/chamados` | Cadastra um novo chamado | `201` |
| `PUT` | `/chamados/{id}` | Atualiza os dados de um chamado existente | `200` / `404` |
| `DELETE` | `/chamados/{id}` | Remove um chamado do banco | `204` / `404` |

## Como configurar e executar (Codespaces + PostgreSQL)

1. Garanta o contêiner/serviço PostgreSQL ativo em `localhost:5432` (ex.: `chamados-pg`).
2. Configure as propriedades de conexão (`spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password` e `spring.jpa.hibernate.ddl-auto`).
3. Suba a API na porta `8080`:

```bash
./mvnw spring-boot:run

Consulte as requisições de referência em testes.http e os prints/registros em docs/evidencias/.

Análise técnica
Alterações em relação ao Trabalho 01
Substituição da lista/coleção em memória por persistência relacional no PostgreSQL.
Introdução de DTOs para desacoplar o contrato JSON externo da entidade persistida.
Adição dos endpoints PUT /chamados/{id} (atualização no mesmo registro) e DELETE /chamados/{id} (remoção definitiva).
Padronização das respostas HTTP (200, 201, 204 e 404 para IDs inexistentes).
Substituição do armazenamento em memória por Spring Data JPA e Repository
O controller/serviço deixou de manipular um ArrayList volátil e passou a delegar consultas, filtros, buscas e gravações ao ChamadoRepository.
Os filtros por setor, prioridade, título, críticos e resumo por status passaram a ser resolvidos via consultas derivadas/JPQL no repositório, mantendo os contratos do Trabalho 01.
Persistência no PostgreSQL e seed inicial
A entidade Chamado é mapeada para tabela no PostgreSQL mantendo id, titulo, solicitante, setor, prioridade e status.
O DataInitializer popula dados iniciais de demonstração (mínimo de 10 chamados) sem duplicar registros em reinicializações, garantindo que alterações e novos cadastros sobrevivam ao restart da aplicação.
Diferença entre entidade JPA e DTO
Entidade JPA (Chamado): representa o estado persistido no banco (mapeamento relacional, ciclo de vida gerenciado pelo EntityManager/JPA).
DTO (entrada e saída): define exatamente o payload aceito no POST/PUT e o formato retornado pela API, evitando expor detalhes internos de persistência ou acoplar mudanças de schema ao contrato HTTP.
Operações de atualização (PUT) e exclusão (DELETE)
PUT /chamados/{id}: busca o registro no ChamadoRepository; se não existir, retorna 404. Se existir, atualiza os campos da entidade gerenciada e salva, preservando o mesmo id (sem criar duplicata), retornando 200.
DELETE /chamados/{id}: verifica a existência do id (retornando 404 se ausente) e executa a remoção no PostgreSQL, retornando 204.
Evidências de testes

Os registros em docs/evidencias/ cobrem as 10 operações exigidas (listagem, consulta por ID, filtros por setor/prioridade/título, críticos, resumo por status, POST 201, PUT 200, DELETE 204, além de 404 em ID inexistente) e a verificação de persistência após reinício da aplicação (incluindo o registro de teste ed8bdea2-4b53-43d6-a5aa-357786fd3609).