# API de Chamados — Trabalho 02

Evolução da API REST para gerenciamento de chamados de suporte técnico desenvolvida no Trabalho 01. Esta versão preserva os contratos anteriores e adiciona persistência em PostgreSQL via Spring Data JPA, operações completas de atualização e exclusão, DTOs para entrada e saída e padronização dos códigos HTTP.

## Tecnologias e requisitos

* **Linguagem e framework:** Java e Spring Boot
* **Persistência:** Spring Data JPA e PostgreSQL
* **Formato de dados:** JSON
* **Entidade principal:** `Chamado` (`id`, `titulo`, `solicitante`, `setor`, `prioridade` e `status`)
* **Carga inicial:** Seed com pelo menos 10 chamados fictícios para demonstração

## Endpoints e contratos

| Método | Rota | Finalidade | Códigos HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/chamados` | Lista todos os chamados | `200` |
| `GET` | `/chamados/{id}` | Consulta chamado por ID | `200`, `404` |
| `GET` | `/chamados/setor?nome=financeiro` | Filtra por setor | `200` |
| `GET` | `/chamados/prioridade?nivel=alta` | Filtra por prioridade | `200` |
| `GET` | `/chamados/busca?texto=impressora` | Busca por título | `200` |
| `GET` | `/chamados/criticos` | Lista chamados críticos | `200` |
| `GET` | `/chamados/resumo` | Retorna quantidades por status | `200` |
| `POST` | `/chamados` | Cadastra novo chamado | `201` |
| `PUT` | `/chamados/{id}` | Atualiza chamado existente | `200`, `404` |
| `DELETE` | `/chamados/{id}` | Remove chamado do banco | `204`, `404` |

## Análise técnica

### Alterações em relação ao Trabalho 01
O projeto reutilizou a base anterior preservando os oito endpoints iniciais e os atributos do chamado. As mudanças centrais foram a substituição do armazenamento em memória por banco relacional, a separação entre contratos de API e modelo persistido via DTOs, a inclusão de `PUT` e `DELETE` e o retorno consistente de `200`, `201`, `204` e `404`.

### Substituição do armazenamento em memória por Spring Data JPA e Repository
As coleções Java voláteis deixaram de ser a fonte de verdade da aplicação. Listagens, filtros (`setor`, `prioridade`, `busca`, `criticos`, `resumo`), inserções, atualizações e exclusões passaram a ser delegadas a um `Repository` do Spring Data JPA, mantendo a compatibilidade com os parâmetros esperados pelo cliente.

### Persistência no PostgreSQL
A entidade JPA mapeia os campos do chamado para a tabela no PostgreSQL. A inicialização garante a população de registros de demonstração sem impedir que alterações, inclusões e remoções permaneçam íntegras após reinicializações da aplicação.

### Diferença entre entidade JPA e DTO
A entidade JPA representa o registro persistido e o ciclo de vida gerenciado pelo provedor de persistência. Os DTOs definem os payloads de entrada (cadastro e atualização) e de saída da API, evitando expor detalhes internos do banco ou acoplar mudanças de tabela ao JSON externo.

### Operações de atualização e exclusão
* **`PUT /chamados/{id}`:** localiza o chamado no repositório (retornando `404` se inexistente), aplica as alterações sobre o registro existente e persiste a atualização, sem criar duplicatas (`200`).
* **`DELETE /chamados/{id}`:** valida a existência do identificador (retornando `404` se ausente) e remove o registro do PostgreSQL (`204`).

## Configuração e execução

1. Suba uma instância do PostgreSQL e crie/configure o banco de dados da aplicação.
2. Defina URL, usuário, senha e propriedades do JPA na configuração do projeto.
3. Execute a aplicação com o comando de build do repositório (ex.: `./mvnw spring-boot:run`).
4. Valide os fluxos usando os exemplos de requisição do projeto e confira os registros em `docs/evidencias/` (incluindo as 10+ operações exigidas, respostas JSON, códigos HTTP e persistência após reinício).