# Payment Service

Microsservico responsavel por processar pagamento mock, consultar pagamentos e publicar evento RabbitMQ quando um pagamento e aprovado.

- Porta: `8082`
- Banco: `postgres-payment`
- Banco local no Compose: `payment_db`
- Usuario: `payment_user`
- Porta local do Postgres: `5436`
- Exchange RabbitMQ: `payment.events`
- Routing key: `payment.approved`

## Responsabilidades

- Receber solicitacoes de pagamento do `order-service`
- Validar `orderId`, `amount` e `correlationId`
- Processar pagamento mock
- Persistir pagamentos no banco proprio
- Consultar pagamento por id
- Publicar evento `payment.approved` no RabbitMQ quando o pagamento for aprovado
- Propagar `correlationId` no evento RabbitMQ

O `payment-service` nao chama o `notification-service` diretamente. A notificacao da cozinha ocorre de forma assincrona pelo consumo do evento RabbitMQ.

## Arquitetura

O servico segue arquitetura hexagonal:

```text
src/main/java/br/com/lanchonete/payment
├── core
├── domain
├── business
├── httpresources
├── persistence
└── messaging
```

`core/business/payment` contem as interfaces dos casos de uso:

- `ProcessPaymentUseCase`
- `FindPaymentByIdUseCase`

`core/persistence/payment` contem a porta de persistencia:

- `PaymentPersistencePort`

`core/messaging/producers/payment` contem a porta de mensageria para producao de eventos:

- `PaymentApprovedEventProducerPort`

`business/payment` contem as implementacoes dos casos de uso e validacoes de negocio.

`domain/payment` contem a entidade `Payment` e o enum `PaymentStatus`.

`domain/exceptions/payment` contem excecoes especificas de pagamento.

`httpresources` contem controller, DTOs, mapper HTTP e handler global de excecoes.

`persistence` contem adapter, model JPA, repository Spring Data e mapper de persistencia.

`messaging` contem a configuracao RabbitMQ e o producer que implementa a porta de mensageria.

## Fluxo

Processamento de pagamento:

```text
order-service
→ payment-service POST /payments
→ payment-service valida dados
→ payment-service salva pagamento APPROVED
→ payment-service publica evento payment.approved
→ notification-service consome evento
```

## Endpoints

Processar pagamento:

```http
POST /payments
```

Headers:

```http
X-Correlation-Id: abc123
```

Request:

```json
{
  "orderId": 1,
  "amount": 45.50,
  "correlationId": "abc123"
}
```

Response:

```json
{
  "paymentId": 10,
  "orderId": 1,
  "status": "APPROVED"
}
```

Buscar pagamento:

```http
GET /payments/{id}
```

Response:

```json
{
  "paymentId": 10,
  "orderId": 1,
  "status": "APPROVED"
}
```

Health check:

```http
GET /health
```

## Evento Publicado

Exchange:

```text
payment.events
```

Routing key:

```text
payment.approved
```

Payload:

```json
{
  "eventType": "PAYMENT_APPROVED",
  "correlationId": "abc123",
  "paymentId": 10,
  "orderId": 1,
  "status": "APPROVED",
  "createdAt": "2026-08-01T15:00:00"
}
```

O evento tambem propaga o header:

```http
X-Correlation-Id: abc123
```

## Observabilidade

O `correlationId` deve nascer no `order-service` e chegar ao `payment-service` via HTTP.

O `payment-service` registra logs no formato:

```text
[PAYMENT] correlationId=abc123 orderId=1 paymentId=10
```

Se o header `X-Correlation-Id` for enviado e estiver diferente do `correlationId` do body, a requisicao e rejeitada como invalida.

## Como Rodar com Docker Compose Geral

Na raiz do projeto:

```bash
docker compose up --build
```

O Compose geral sobe o `payment-service`, seu PostgreSQL e o RabbitMQ.

Servicos expostos:

- Aplicacao: `http://localhost:8082`
- PostgreSQL: `localhost:5436`
- RabbitMQ: `localhost:5672`
- RabbitMQ Management: `http://localhost:15672`

Health check:

```bash
curl http://localhost:8082/health
```

Para parar:

```bash
docker compose down
```

Para parar e remover os volumes:

```bash
docker compose down -v
```

## Como Subir Apenas o Banco do Payment Service

O `payment-service` possui um `docker-compose.yml` proprio para subir apenas o PostgreSQL necessario para desenvolvimento local.

Dentro da pasta do servico:

```bash
cd payment-service
docker compose up -d
```

Esse comando sobe:

- `postgres-payment`
- banco `payment_db`
- usuario `payment_user`
- porta local `5436`

Depois rode a aplicacao localmente:

```bash
mvn spring-boot:run
```

Para parar o banco:

```bash
docker compose down
```

Para parar e remover o volume do banco:

```bash
docker compose down -v
```

## Como Rodar Localmente

Requisitos:

- Java 21
- Maven
- PostgreSQL ou Docker para subir o banco local do servico
- RabbitMQ para publicar eventos

Suba o PostgreSQL com o Compose local do servico:

```bash
docker compose up -d
```

Com RabbitMQ disponivel em `localhost:5672`, rode a aplicacao:

```bash
mvn spring-boot:run
```

A aplicacao ficara disponivel em:

```text
http://localhost:8082
```

## Como Rodar Somente com Docker

Construa a imagem:

```bash
docker build -t payment-service .
```

Se o PostgreSQL e o RabbitMQ estiverem em outros containers, crie uma rede:

```bash
docker network create lanchonete-network
docker network connect lanchonete-network postgres-payment
docker network connect lanchonete-network rabbitmq
```

Rode o servico:

```bash
docker run --name payment-service \
  --network lanchonete-network \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres-payment:5432/payment_db \
  -e SPRING_DATASOURCE_USERNAME=payment_user \
  -e SPRING_DATASOURCE_PASSWORD=payment_password \
  -e SPRING_RABBITMQ_HOST=rabbitmq \
  -e SPRING_RABBITMQ_PORT=5672 \
  -p 8082:8082 \
  payment-service
```

## Validacao

Valide o empacotamento:

```bash
mvn clean package -DskipTests
```

No estado atual, o modulo compila com sucesso. Nao ha testes automatizados criados para o `payment-service`.

## Banco de Dados

O servico usa Spring Data JPA com PostgreSQL. A configuracao padrao esta em `src/main/resources/application.yml`:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5436/payment_db
SPRING_DATASOURCE_USERNAME=payment_user
SPRING_DATASOURCE_PASSWORD=payment_password
```

## RabbitMQ

A configuracao padrao esta em `src/main/resources/application.yml`:

```text
SPRING_RABBITMQ_HOST=localhost
SPRING_RABBITMQ_PORT=5672
SPRING_RABBITMQ_USERNAME=guest
SPRING_RABBITMQ_PASSWORD=guest
```
