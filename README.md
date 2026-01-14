# Sistema de Gestão Comercial (Java + JPA)

Projeto desenvolvido em **Java puro**, utilizando **JPA (Hibernate)** para persistência de dados, com foco em **Programação Orientada a Objetos**, **modelagem correta de banco de dados** e **arquitetura em camadas**.

O sistema roda no **console**, com menu interativo (`while + switch`), permitindo o gerenciamento completo de **Clientes**, **Produtos** e **Pedidos**.

---

## Objetivo do Projeto

Este projeto foi criado com fins educacionais para:
- Praticar Java puro
- Entender JPA e Hibernate na prática
- Trabalhar com relacionamentos entre entidades
- Aplicar boas práticas de arquitetura
- Simular um sistema real de vendas

---

## Conceitos Aplicados

- Programação Orientada a Objetos (POO)
- Java puro (sem Spring Boot)
- JPA / Hibernate
- MySQL
- Arquitetura em camadas (Model, DAO, Service)
- Relacionamentos entre entidades
- Uso de `BigDecimal` para valores monetários
- Menu interativo no console

---

## Estrutura do Projeto
```
src
 ├── main
 │   └── Main.java
 ├── model
 │   ├── Cliente.java
 │   ├── Produto.java
 │   ├── Pedido.java
 │   └── PedidoProduto.java
 ├── dao
 │   ├── ClienteDAO.java
 │   ├── ProdutoDAO.java
 │   ├── PedidoDAO.java
 │   └── PedidoProdutoDAO.java
 └── service
     ├── ClienteService.java
     ├── ProdutoService.java
     └── PedidoService.java
     └── PedidoProdutoService.java
```
---

## Entidades do Sistema

### Cliente
- id
- nome
- email

### Produto
- id
- nome
- preço (BigDecimal)

### Pedido
- id
- data
- cliente
- total
- lista de itens

### PedidoProduto (Entidade Intermediária)
Responsável por resolver corretamente o relacionamento **N:N** entre Pedido e Produto.

Campos:
- id
- pedido
- produto
- quantidade
- preço unitário

---

## Funcionalidades

- CRUD completo de Cliente
- CRUD completo de Produto
- Criar, buscar, lista e excluir Pedido
- Remoção em cascata dos itens do pedido

---

## Como Executar

1. Configure o banco MySQL
2. Ajuste o persistence.xml
3. Execute a classe Main
4. Utilize o menu no console

---

## Autor

Rian Arruda Costa  
GitHub: https://github.com/Rian-dev-cod  
LinkedIn: https://www.linkedin.com/in/rian-dev-?
