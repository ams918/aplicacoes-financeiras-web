# Sistema de Controle de Aplicações Financeiras

Sistema modular para gestão de ativos financeiros, incluindo renda fixa, variável, previdência e um módulo especializado em mensageria para duplicatas e títulos.

## Tecnologias Utilizadas

O projeto foi desenvolvido utilizando as seguintes tecnologias e ferramentas:

### Linguagem e Framework Base
*   **Java 21:** Versão mais recente do JDK para aproveitar as novas funcionalidades da linguagem.
*   **Spring Boot 3.2.5:** Framework principal para criação de microserviços e aplicações web robustas.

### Persistência de Dados
*   **MySQL 8.0:** Banco de dados relacional para armazenamento de entidades complexas.
*   **Spring Data JPA / Hibernate:** Para mapeamento objeto-relacional (ORM) e abstração da camada de dados.
*   **Flyway/Hibernate DDL Auto:** Gestão de esquemas de banco de dados.

### Mensageria e Integração
*   **RabbitMQ:** Broker de mensagens utilizado para processamento assíncrono de resumos de carteira e consultas de títulos.
*   **Spring AMQP:** Integração simplificada com o protocolo RabbitMQ.

### Arquitetura e Bibliotecas Auxiliares
*   **Arquitetura Modular (Multi-module Maven):** Separação de responsabilidades em módulos (`common`, `services`, `web`, `messaging`).
*   **Lombok:** Para redução de código boilerplate (Getters, Setters, Builders, etc.).
*   **MapStruct:** Para mapeamento eficiente e performático entre DTOs e Entidades.
*   **Maven:** Gestão de dependências e build do ciclo de vida do projeto.

### Infraestrutura e DevOps
*   **Docker & Docker Compose:** Containerização de toda a stack (Banco, MQ e Aplicações) para portabilidade total.
*   **Multi-stage Builds:** Dockerfiles otimizados para garantir imagens leves e seguras.

---

## Como utilizar

1.  **Executar toda a arquitetura:**
    ```bash
    docker-compose up -d --build
    ```
2.  **Acessar o RabbitMQ:** [http://localhost:15672](http://localhost:15672) (Usuário/Senha: `guest`)
3.  **Acessar as APIs principais:**
    *   **Contas:** [http://localhost:8081](http://localhost:8081)
    *   **Renda Fixa:** [http://localhost:8082](http://localhost:8082)
    *   **Renda Variável:** [http://localhost:8083](http://localhost:8083)
    *   **Duplicatas:** [http://localhost:8084](http://localhost:8084)
