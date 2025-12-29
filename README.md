# curso-springboot

API REST simples para gerenciar medicamentos (Medicine). Projeto Spring Boot (Maven) usado para estudos.

## Visão geral

- Aplicação: CRUD básico para `Medicine` com ativação/desativação lógica.
- Pacote principal: `com.remedios.estudo.curso`
- Controller principal: `src/main/java/com/remedios/estudo/curso/controllers/MedicineController.java`
- Entidades/DTOs: `src/main/java/com/remedios/estudo/curso/medicine/`
- Migrações: `src/main/resources/db/migration/` (Flyway)

## Tecnologias

- Java 21
- Spring Boot 3.4.1
- Spring Web, Spring Data JPA
- Flyway para migrações de banco
- MySQL (driver incluído) — configuração por `application.properties`
- Maven (wrapper disponível `./mvnw`)
- Docker Compose (arquivo `docker-compose.yml`) fornece um serviço MySQL e phpMyAdmin

## Configuração padrão (application.properties)

As configurações atualmente no projeto apontam para um MySQL local com as seguintes credenciais (altere conforme necessário):

- URL: jdbc:mysql://localhost:3306/medicines_api
- Usuário: app_user
- Senha: app_pass

Flyway está habilitado (`spring.flyway.enabled=true`) e as migrações estão em `src/main/resources/db/migration`.

## Como executar (localmente)

1. Iniciar o banco com Docker Compose (opcional, recomendado para desenvolvimento rápido):

```bash
# no shell fish
docker compose up -d --build
```

O phpMyAdmin ficará acessível em http://localhost:8081 (usuário: `app_user`, senha: `app_pass`, host: `mysql`).

2. Construir a aplicação:

```bash
./mvnw clean package
```

3. Executar com o wrapper Maven:

```bash
./mvnw spring-boot:run
```

ou executar o jar gerado:

```bash
java -jar target/*.jar
```

4. Rodar testes:

```bash
./mvnw test
```

## Endpoints

Base URL: http://localhost:8080

- POST /medicines
  - Cria um novo medicamento.
  - Body (JSON):

```json
{
  "name": "Paracetamol",
  "method": "ORAL",
  "batch": "L2025",
  "validate": "2026-12-31",
  "quantity": 100,
  "laboratory": "MEDLEY"
}
```

  - Resposta: 201 Created com o recurso criado (tipo `DataGetMedicine`).

- GET /medicines
  - Retorna todos os medicamentos com `active = true`.
  - Resposta: 200 OK, lista de `DataGetMedicine`.

- GET /medicines/{id}
  - Retorna um medicamento por id.
  - Resposta: 200 OK, `DataGetMedicine`.

- PUT /medicines
  - Atualiza um medicamento existente.
  - Body (JSON):

```json
{
  "id": 1,
  "name": "Paracetamol 500mg",
  "method": "ORAL",
  "laboratory": "ACHE"
}
```

  - Resposta: 200 OK com o objeto atualizado (`DataGetMedicine`).

- DELETE /medicines/{id}
  - Remove permanentemente o registro (chamada a `deleteById`).
  - Resposta: 204 No Content.

- DELETE /medicines/disable/{id}
  - Desativa logicamente o registro (campo `active` para `false`).
  - Resposta: 204 No Content.

- PUT /medicines/activate/{id}
  - Ativa um registro desativado (`active` para `true`).
  - Resposta: 204 No Content.

## Formatos, validações e enums

- `validate` deve ser uma data no futuro (annotação `@Future`). Use formato ISO (YYYY-MM-DD).
- Enum `Method` disponível: ORAL, NASAL, VENOSO, INTRAMUSCULAR, RETAL
- Enum `Laboratory` disponível: MEDLEY, ACHE

## Observações importantes

- O projeto usa `spring.jpa.hibernate.ddl-auto=validate` por padrão — isso exige que o esquema do banco corresponda às entidades. As migrações Flyway em `src/main/resources/db/migration` criam/alteram a tabela `medicine`.
- O controller utiliza `getReferenceById` para operações de leitura/atualização; se o id não existir, o JPA lançará uma exceção (geralmente `EntityNotFoundException`). Você pode adicionar tratamento global de exceções para retornos mais amigáveis.
- Lombok está presente para reduzir boilerplate (`@Getter`, `@Setter`, etc.). Configure sua IDE para suportar Lombok se necessário.

## Estrutura de pastas

- src/main/java — código fonte
- src/main/resources — recursos e migrações
- src/test/java — testes
- docker-compose.yml — serviço MySQL + phpMyAdmin (desenvolvimento)

## Próximos passos sugeridos

- Adicionar tratamento de erros (ControllerAdvice) para retornar status/erros mais claros.
- Implementar paginação e filtros para `GET /medicines`.
- Adicionar integração contínua para build e testes automáticos.

---

Se quiser, posso também:
- gerar exemplos de requests curl / HTTPie;
- adicionar um arquivo Postman/Insomnia com as coleções de endpoints;
- criar um ControllerAdvice básico para tratamento de exceções.

Diga qual você prefere que eu adicione a seguir.
