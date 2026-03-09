# 🏭 Gerenciador de Produção (API)

Uma API RESTful desenvolvida em Spring Boot para o gerenciamento de matérias-primas, cadastro de receitas de produtos e cálculo otimizado de produção industrial.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 4.0.3** (Web, Data JPA, Validation)
* **PostgreSQL**
* **Springdoc OpenAPI (Swagger)** para documentação
* **JUnit 5 & Mockito** para testes unitários

---

## 📋 Pré-requisitos

Certifique-se de ter instalado em sua máquina:
* Java Development Kit (JDK) 21
* Maven
* PostgreSQL (rodando na porta padrão 5432)

---

## ⚙️ Configuração do Banco de Dados

1. Crie um banco de dados no PostgreSQL chamado `gerenciador_producao`.
2. As tabelas serão criadas automaticamente pelo Hibernate (`ddl-auto: update`) ao iniciar o projeto.
3. Configure as credenciais no arquivo `src/main/resources/application.yml` com o seu usuário e senha local:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/gerenciador_producao
    username: seu_usuario_aqui
    password: sua_senha_aqui