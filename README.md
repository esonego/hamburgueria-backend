# Hamburgueria API
[![Versão](https://img.shields.io/github/v/release/esonego/hamburgueria-backend?label=vers%C3%A3o)](https://github.com/esonego/hamburgueria-backend/releases/latest)

Sistema de backend para uma hamburgueria, sendo possível cadastrar, consultar, editar e deletar produtos (lanches e bebidas) e com pedidos.

## Stack

Principais ferramentas e tecnologicas para desenvolver o sistema.

- Java 21
- Spring boot
- PostgreSQL 18
- Swagger UI 3.2.1

## Relacionamento das entidades

Entidades e como elas se relacionam entre si.

```mermaid
erDiagram
    pedidos {
        serial id PK
        int cliente_id FK
        timestamp data_pedido
    }
    bebidas {
        serial id PK
        varchar(100) nome
        numeric(10,2) preco_venda
        numeric(10,2) preco_custo
    }
    lanches {
        serial id PK
        varchar(100) nome
        numeric(10,2) preco_venda
        numeric(10,2) preco_custo
    }
    ingredientes {
        serial id PK
        int lanche_id FK
        varchar(100) ingredientes
    }
    item_pedidos {
        serial id PK
        int pedido_id FK
        int lanche_id FK
        int bebida_id FK
    }
    clientes {
        serial id PK
        varchar(100) nome
        varchar(150) sobrenome
        varchar(150) email UK
        varchar(11) telefone
        varchar(8) cep
        varchar(150) rua
        integer numero
        varchar(100) complemento
    }
    clientes ||--o{ pedidos : "cliente_id"
    pedidos ||--o{ item_pedidos : "pedido_id"
    lanches ||--o{ item_pedidos : "lanche_id"
    bebidas ||--o{ item_pedidos : "bebida_id"
    lanches ||--o{ ingredientes : "lanche_id"
```
