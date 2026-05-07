# Spring Security API

Uma API simples de autenticação e verificação de usuários utilizando tokens JWT.

## Funcionalidades

- **Register**: ao acessar a rota `/auth/register`, o usuário pode se registrar na aplicação informando nome, email e senha.

- **Login**: após registrado, o usuário pode acessar a rota `/auth/login` para se autenticar com email e senha, após ele receber um access token e um refresh token.

- **Refresh Token**: após a autenticação, o usuário recebe um access token e um refresh token.  
O access token possui duração de 4 horas. Após esse período, ele se torna inválido e precisa ser renovado.  
Através da rota `/auth/refresh`, enviando o refresh token no body da requisição, o usuário receberá um novo access token e um novo refresh token.

- **Usuário**
  - Um usuário autenticado pode consultar suas informações acessando a rota `/me`.
  - Um usuário autenticado pode alterar suas informações acessando a rota `/me`, como:
    - nome
    - email
    - telefone

## Tecnologias

- Java 21
- Spring Boot
  - Spring Web
  - Spring Security
  - Spring Data JPA
- PostgreSQL
- JWT (Auth0)

## ⚠️ Observação

Este é um repositório de estudos e testes.  
O projeto ainda pode receber futuras atualizações e melhorias.
