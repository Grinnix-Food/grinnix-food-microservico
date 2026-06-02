# Notification Service

Microsservico responsavel por consumir eventos RabbitMQ de pagamento aprovado, registrar historico de notificacoes e enviar e-mail para a cozinha via MailHog.

- Porta: `8084`
- Banco: `postgres-notification`
- Banco local no Compose: `notification_db`
- Usuario: `notification_user`
- Porta local do Postgres: `5437`
- Queue RabbitMQ: `notification.queue`
- Exchange RabbitMQ: `payment.events`
- Routing key: `payment.approved`
- MailHog SMTP: `localhost:1025`
- MailHog UI: `http://localhost:8025`

## Responsabilidades

- Consumir eventos `payment.approved` publicados pelo `payment-service`
- Validar `orderId`, `paymentId`, `status` e `correlationId`
- Enviar e-mail para a cozinha via MailHog
- Registrar historico das notificacoes no banco proprio
- Registrar notificacoes com status `SENT` ou `FAILED`
- Propagar `correlationId` nos logs

O `notification-service` nao chama o `payment-service` por HTTP. A comunicacao ocorre exclusivamente via RabbitMQ.

## Arquitetura

O servico segue arquitetura hexagonal:

```text
src/main/java/br/com/lanchonete/notification
├── core
├── domain
├── business
├── httpresources
├── persistence
├── messaging
└── email
```

`core/business/notification` contem as interfaces dos casos de uso:

- `RegisterPaymentApprovedNotificationUseCase`
- `FindNotificationByIdUseCase`
- `FindNotificationsUseCase`

`core/persistence/notification` contem a porta de persistencia:

- `NotificationPersistencePort`

`core/messaging/consumers/payment` contem a porta de mensageria para consumo de eventos:

- `PaymentApprovedEventConsumerPort`

`core/email/notification` contem a porta de envio de e-mail:

- `NotificationEmailPort`

`business/notification` contem as implementacoes dos casos de uso e validacoes de negocio.

`domain/notification` contem as entidades `Notification`, `PaymentApprovedEvent` e `NotificationStatus`.

`domain/exceptions/notification` contem excecoes especificas de notificacao.

`httpresources` contem controller, DTOs, mapper HTTP e handler global de excecoes.

`persistence` contem adapter, model JPA, repository Spring Data e mapper de persistencia.

`messaging` contem a configuracao RabbitMQ e o consumer que implementa a entrada por evento.

`email` contem o adapter SMTP usado para enviar mensagens ao MailHog.

## Fluxo

```text
payment-service
-> RabbitMQ exchange payment.events
-> queue notification.queue
-> notification-service consome evento
-> notification-service envia e-mail via MailHog
-> notification-service registra historico no postgres-notification
```

## Evento Consumido

Exchange:

```text
payment.events
```

Routing key:

```text
payment.approved
```

Queue:

```text
notification.queue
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

Header esperado:

```http
X-Correlation-Id: abc123
```

## Endpoints

Listar notificacoes:

```http
GET /notifications
```

Buscar notificacao:

```http
GET /notifications/{id}
```

Response:

```json
{
  "id": 1,
  "orderId": 1,
  "paymentId": 10,
  "correlationId": "abc123",
  "email": "cozinha@lanchonete.local",
  "subject": "Pedido enviado para cozinha",
  "message": "Pedido #1 foi aprovado e enviado para cozinha.",
  "status": "SENT",
  "errorMessage": null,
  "createdAt": "2026-06-02T10:00:00-03:00"
}
```

Health check:

```http
GET /health
```

## Observabilidade

O servico registra logs no formato:

```text
[NOTIFICATION] correlationId=abc123 orderId=1 paymentId=10
```

## Como Rodar com Docker Compose Geral

Na raiz do projeto:

```bash
docker compose up --build
```

Servicos expostos:

- Aplicacao: `http://localhost:8084`
- PostgreSQL: `localhost:5437`
- MailHog UI: `http://localhost:8025`
- RabbitMQ Management: `http://localhost:15672`

Health check:

```bash
curl http://localhost:8084/health
```

Para acompanhar os e-mails recebidos:

```text
http://localhost:8025
```

## Como Subir Dependencias Locais

O `notification-service` possui um `docker-compose.yml` proprio para subir PostgreSQL, RabbitMQ e MailHog para desenvolvimento local.

Dentro da pasta do servico:

```bash
cd notification-service
docker compose up -d
```

Esse comando sobe:

- `postgres-notification`
- banco `notification_db`
- usuario `notification_user`
- porta local `5437`
- `rabbitmq`
- RabbitMQ local `5672`
- RabbitMQ Management local `15672`
- `mailhog`
- SMTP local `1025`
- UI local `8025`

Depois rode a aplicacao:

```bash
mvn spring-boot:run
```

## Como Rodar Somente com Docker

Construa a imagem:

```bash
docker build -t notification-service .
```

Se o PostgreSQL, RabbitMQ e MailHog estiverem em outros containers, crie uma rede:

```bash
docker network create lanchonete-network
docker network connect lanchonete-network postgres-notification
docker network connect lanchonete-network rabbitmq
docker network connect lanchonete-network mailhog
```

Rode o servico:

```bash
docker run --name notification-service \
  --network lanchonete-network \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres-notification:5432/notification_db \
  -e SPRING_DATASOURCE_USERNAME=notification_user \
  -e SPRING_DATASOURCE_PASSWORD=notification_password \
  -e SPRING_RABBITMQ_HOST=rabbitmq \
  -e SPRING_RABBITMQ_PORT=5672 \
  -e SPRING_MAIL_HOST=mailhog \
  -e SPRING_MAIL_PORT=1025 \
  -p 8084:8084 \
  notification-service
```

## Validacao

Valide o empacotamento:

```bash
mvn clean package -DskipTests
```

No estado atual, nao ha testes automatizados criados para o `notification-service`.

## Banco de Dados

O servico usa Spring Data JPA com PostgreSQL. A configuracao padrao esta em `src/main/resources/application.yml`:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5437/notification_db
SPRING_DATASOURCE_USERNAME=notification_user
SPRING_DATASOURCE_PASSWORD=notification_password
```

## RabbitMQ

Configuracao padrao:

```text
SPRING_RABBITMQ_HOST=localhost
SPRING_RABBITMQ_PORT=5672
SPRING_RABBITMQ_USERNAME=guest
SPRING_RABBITMQ_PASSWORD=guest
```

## MailHog

Configuracao padrao:

```text
SPRING_MAIL_HOST=localhost
SPRING_MAIL_PORT=1025
KITCHEN_EMAIL=cozinha@lanchonete.local
```
