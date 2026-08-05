# 📅 Sistema de Agendamento

Sistema de agendamento desenvolvido com Java e Spring Boot, utilizando uma arquitetura baseada em microsserviços, comunicação assíncrona com RabbitMQ, autenticação com Spring Security e infraestrutura em nuvem através da AWS.

O projeto foi desenvolvido com foco em aplicar conceitos e práticas utilizados no desenvolvimento de aplicações backend reais.

## 🚀 Tecnologias

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- PostgreSQL
- RabbitMQ
- Docker
- Docker Compose
- AWS
- Maven
- Swagger / OpenAPI
- Git / GitHub

## 🏗️ Arquitetura

A aplicação foi desenvolvida utilizando **microsserviços**, separando responsabilidades entre diferentes aplicações.

### Microsserviços

- **Agendamento** — responsável pelas principais regras de negócio e gerenciamento dos agendamentos.
- **Notificação** — responsável pelo processamento das notificações recebidas através do RabbitMQ.

A comunicação entre os microsserviços é realizada de forma assíncrona através do **RabbitMQ**.

```text
                  ┌────────────────────┐
                  │      Cliente       │
                  └─────────┬──────────┘
                            │
                            ▼
                  ┌────────────────────┐
                  │  Agendamento API   │
                  │    Spring Boot     │
                  └──────┬───────┬─────┘
                         │       │
                         │       ▼
                         │   ┌──────────┐
                         │   │ RabbitMQ │
                         │   └────┬─────┘
                         │        │
                         │        ▼
                         │  ┌──────────────┐
                         │  │ Notificação  │
                         │  │     API      │
                         │  └──────────────┘
                         │
                         ▼
                  ┌────────────────┐
                  │   PostgreSQL   │
                  └────────────────┘