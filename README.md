# Sistema de Pedidos de Lanchonete

Projeto de microsservicos para o trabalho de Sistemas Distribuidos. O objetivo e demonstrar comunicacao sincrona via HTTP, comunicacao assincrona via RabbitMQ, isolamento de banco de dados, resiliencia e arquitetura hexagonal.

## Arquitetura Geral

Cada microsservico segue arquitetura hexagonal, separando dominio, portas, casos de uso e adapters.

A estrutura base adotada para os servicos e:

```text
src/main/java
├── core
├── domain
├── business
├── httpresources
├── persistence
└── messaging
```

`core` contem as portas da aplicacao. Em `core/business` ficam as interfaces dos casos de uso, sempre uma interface por caso de uso. Em `core/persistence` ficam as portas de persistencia. Portas de saida HTTP podem ficar em `core/http`.

`domain` contem entidades de dominio e excecoes especificas. Nao deve depender de Spring, JPA ou HTTP.

`business` contem as implementacoes dos casos de uso, organizadas por entidade. Esta camada substitui a antiga camada `application`.

`httpresources` contem controllers, DTOs, handlers, mappers HTTP e clients HTTP. O nome nao usa hifen porque pacotes Java precisam ser identificadores validos.

`persistence` contem adapters, models JPA, repositories Spring Data e mappers de persistencia.

`messaging` deve existir apenas nos servicos que publicam ou consomem eventos RabbitMQ.

Configuracoes nao ficam em uma camada global obrigatoria. Quando uma configuracao for necessaria, ela deve ficar na camada relacionada ao assunto.

## Microsservicos

`order-service`

- Porta: `8081`
- Banco: `postgres-order`
- Responsavel por criar, listar, buscar, cancelar e pagar pedidos.
- Consulta o `menu-service` para validar produtos.
- Aciona o `payment-service` para processar pagamentos.
- Documentacao especifica: `order-service/README.md`.

`payment-service`

- Porta: `8082`
- Banco: `postgres-payment`
- Responsavel por processar pagamento mock e consultar pagamentos.
- Publica evento RabbitMQ quando um pagamento e aprovado.
- Documentacao especifica: `payment-service/README.md`.

`menu-service`

- Porta: `8083`
- Banco: `postgres-menu`
- Responsavel pelo CRUD de produtos, disponibilidade e precos.
- Documentacao especifica: `menu-service/README.md`.

`notification-service`

- Porta: `8084`
- Banco: `postgres-notification`
- Responsavel por consumir eventos RabbitMQ, registrar notificacoes para cozinha e enviar e-mail via MailHog.
- Documentacao especifica: `notification-service/README.md`.

## Como Rodar

Atualmente o `docker-compose.yml` da raiz sobe:

- `postgres-order`
- `postgres-menu`
- `postgres-payment`
- `postgres-notification`
- `rabbitmq`
- `mailhog`
- `menu-service`
- `payment-service`
- `notification-service`
- `order-service`

```bash
docker compose up --build
```

Servicos expostos atualmente:

- `order-service`: `http://localhost:8081`
- `payment-service`: `http://localhost:8082`
- `menu-service`: `http://localhost:8083`
- `notification-service`: `http://localhost:8084`
- `postgres-order`: `localhost:5435`
- `postgres-menu`: `localhost:5434`
- `postgres-payment`: `localhost:5436`
- `postgres-notification`: `localhost:5437`
- `rabbitmq`: `localhost:5672`
- `rabbitmq-management`: `http://localhost:15672`
- `mailhog-smtp`: `localhost:1025`
- `mailhog-ui`: `http://localhost:8025`

Para parar os containers:

```bash
docker compose down
```

Para parar e remover os volumes dos bancos:

```bash
docker compose down -v
```