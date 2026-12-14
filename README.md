# ☕ spring-boot-api

> 🌱 Projeto de estudo: minha primeira API REST com **Java** e **Spring Boot**.

API de gerenciamento de tarefas (to-do) com CRUD completo, validação de dados,
tratamento de erros padronizado e documentação interativa.

![Java](https://img.shields.io/badge/Java-25-1d99f3?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-1d99f3?style=for-the-badge&logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/H2-em%20memória-1d99f3?style=for-the-badge)

## ✨ O que este projeto pratica

- **API REST** com `@RestController` e códigos HTTP corretos (`201 Created` + `Location`, `204`, `404`)
- **Spring Data JPA** com entidade, repositório e consultas derivadas (`findByStatus...`)
- **Bean Validation** (`@NotBlank`, `@Size`) nos DTOs (Java `record`)
- **Tratamento de erros** com `@RestControllerAdvice` no padrão **Problem Details (RFC 9457)**
- **Documentação** automática com **Swagger / OpenAPI** (springdoc)
- **Testes de integração** com JUnit 5 + MockMvc
- **Actuator** para health check

## 🚀 Como rodar

Pré-requisito: **Java 25** (o Maven Wrapper já vem no projeto).

```bash
./mvnw spring-boot:run
```

| Recurso | URL |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI JSON | http://localhost:8080/v3/api-docs |
| Console H2 | http://localhost:8080/h2-console (JDBC: `jdbc:h2:mem:tasks`, usuário `sa`) |
| Health | http://localhost:8080/actuator/health |

Rodar os testes:

```bash
./mvnw test
```

## 📡 Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/api/tasks?status=TODO` | Lista tarefas (filtro opcional: `TODO`, `IN_PROGRESS`, `DONE`) |
| `GET` | `/api/tasks/{id}` | Busca uma tarefa |
| `POST` | `/api/tasks` | Cria uma tarefa |
| `PUT` | `/api/tasks/{id}` | Atualiza uma tarefa |
| `DELETE` | `/api/tasks/{id}` | Remove uma tarefa |

Exemplo:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Estudar Spring Boot", "description": "JPA e validação"}'
```

Erro de validação (`400`):

```json
{
  "title": "Erro de validação",
  "status": 400,
  "detail": "Dados inválidos",
  "errors": { "title": "o título é obrigatório" }
}
```

## 🗂️ Estrutura

```
src/main/java/com/edk1990/tasks
├── SpringBootApiApplication.java
├── common/   → exceções e handler global de erros
└── task/     → entidade, repositório, serviço, controller e DTOs
```

## 🛣️ Próximos passos

- [ ] Paginação e ordenação
- [ ] PostgreSQL com Docker Compose + Flyway
- [ ] Autenticação com Spring Security + JWT
- [ ] Pipeline de CI com GitHub Actions
