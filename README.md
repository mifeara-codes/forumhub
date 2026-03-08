# ForumHub

API REST desenvolvida como challenge do bootcamp ONE Alura - Backend

## Tecnologias
- Java 17
- Spring Boot 3
- MySQL
- Flyway
- Spring Security
- JWT

## Como rodar
- ter Java e MySQL instalados
- criar o banco forumhub no MySQL
- configurar usuário e senha no application.properties
- rodar pelo IntelliJ

## Endpoints
- POST /login - retorna token JWT
- GET /topicos - lista tópicos (precisa de token)
- POST /topicos - cria tópico (precisa de token)
- GET /topicos/{id} - detalha tópico
- PUT /topicos/{id} - atualiza tópico
- DELETE /topicos/{id} - deleta tópico
