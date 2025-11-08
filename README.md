# Microsserviço de Produtos em Kotlin

Este é um microsserviço de exemplo para gerenciamento de produtos, desenvolvido em Kotlin com o framework Spring Boot.

## Funcionalidades

*   Criação, leitura, atualização e exclusão (CRUD) de produtos.
*   Busca de produtos por categoria.
*   Arquitetura em camadas (Domínio, Aplicação, Infraestrutura, Apresentação).

## Tecnologias Utilizadas

*   [Kotlin](https://kotlinlang.org/)
*   [Spring Boot](https://spring.io/projects/spring-boot)
*   [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
*   [H2 Database](https://www.h2database.com/html/main.html) (para desenvolvimento)
*   [Maven](https://maven.apache.org/)

## Como Executar

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/seu-usuario/microservice-produto-kotlin.git
    cd microservice-produto-kotlin
    ```

2.  **Compile e execute o projeto com o Maven:**
    ```bash
    ./mvnw spring-boot:run
    ```

3.  **Acesse a aplicação:**
    A API estará disponível em `http://localhost:8080`.

## Endpoints da API

A seguir, a lista de endpoints disponíveis na API:

### Produtos

*   **Criar Produto**
    *   `POST /api/produtos`
    *   **Corpo da Requisição:**
        ```json
        {
          "nome": "Nome do Produto",
          "descricao": "Descrição do Produto",
          "preco": 100.00,
          "estoque": 10,
          "categoria": "Categoria do Produto"
        }
        ```
    *   **Resposta de Sucesso (201 Created):**
        ```json
        {
          "id": 1,
          "nome": "Nome do Produto",
          "descricao": "Descrição do Produto",
          "preco": 100.00,
          "estoque": 10,
          "categoria": "Categoria do Produto",
          "dataCriacao": "..."
        }
        ```

*   **Listar Todos os Produtos**
    *   `GET /api/produtos`
    *   **Resposta de Sucesso (200 OK):**
        ```json
        [
          {
            "id": 1,
            "nome": "Nome do Produto",
            "descricao": "Descrição do Produto",
            "preco": 100.00,
            "estoque": 10,
            "categoria": "Categoria do Produto",
            "dataCriacao": "..."
          }
        ]
        ```

*   **Buscar Produto por ID**
    *   `GET /api/produtos/{id}`
    *   **Resposta de Sucesso (200 OK):**
        ```json
        {
          "id": 1,
          "nome": "Nome do Produto",
          "descricao": "Descrição do Produto",
          "preco": 100.00,
          "estoque": 10,
          "categoria": "Categoria do Produto",
          "dataCriacao": "..."
        }
        ```

*   **Atualizar Produto**
    *   `PUT /api/produtos/{id}`
    *   **Corpo da Requisição:**
        ```json
        {
          "nome": "Novo Nome do Produto",
          "descricao": "Nova Descrição do Produto",
          "preco": 150.00,
          "estoque": 5,
          "categoria": "Nova Categoria do Produto"
        }
        ```
    *   **Resposta de Sucesso (200 OK):**
        ```json
        {
          "id": 1,
          "nome": "Novo Nome do Produto",
          "descricao": "Nova Descrição do Produto",
          "preco": 150.00,
          "estoque": 5,
          "categoria": "Nova Categoria do Produto",
          "dataCriacao": "..."
        }
        ```

*   **Deletar Produto**
    *   `DELETE /api/produtos/{id}`
    *   **Resposta de Sucesso:** `204 No Content`

*   **Buscar Produtos por Categoria**
    *   `GET /api/produtos/categoria/{categoria}`
    *   **Resposta de Sucesso (200 OK):**
        ```json
        [
          {
            "id": 1,
            "nome": "Nome do Produto",
            "descricao": "Descrição do Produto",
            "preco": 100.00,
            "estoque": 10,
            "categoria": "Categoria do Produto",
            "dataCriacao": "..."
          }
        ]
        ```

## Contribuição

Sinta-se à vontade para contribuir com o projeto. Abra uma issue ou envie um pull request.
