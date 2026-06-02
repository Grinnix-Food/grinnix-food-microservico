# Order Service

Microsservico responsavel por criar, listar, buscar, cancelar e pagar pedidos.

- Porta: `8081`
- Banco: `postgres-order`
- Banco local no Compose: `order_db`
- Usuario: `order_user`
- Porta local do Postgres: `5435`

## Responsabilidades

- Criar pedidos com status `WAITING_PAYMENT`
- Consultar o `menu-service` para validar produtos na criacao do pedido
- Congelar o preco do produto no item do pedido usando `unitPrice`
- Calcular `subtotal` dos itens e `totalAmount` do pedido
- Listar pedidos
- Buscar pedido por id
- Cancelar pedidos ainda nao pagos
- Solicitar pagamento ao `payment-service`
- Atualizar pedido para `PAID` quando o pagamento for aprovado

O `order-service` nao publica eventos RabbitMQ. Pelo contrato atual, o evento `PAYMENT_APPROVED` deve ser publicado pelo `payment-service` depois da aprovacao do pagamento.

## Arquitetura

O servico segue arquitetura hexagonal:

```text
src/main/java/br/com/lanchonete/order
├── core
├── domain
├── business
├── httpresources
└── persistence
```

`core/business/order` contem as interfaces dos casos de uso:

- `CreateOrderUseCase`
- `FindOrderByIdUseCase`
- `FindOrdersUseCase`
- `CancelOrderUseCase`
- `PayOrderUseCase`

`core/persistence/order` contem a porta de persistencia:

- `OrderPersistencePort`

`core/http/product` contem a porta de saida para consulta ao catalogo do `menu-service`.

`core/http/payment` contem a porta de saida para processamento no `payment-service`.

`business/order` contem as implementacoes dos casos de uso.

`domain/order` contem as entidades `Order`, `OrderItem` e `OrderStatus`.

`httpresources` contem controller, DTOs, clients HTTP, mapper HTTP e handler global de excecoes.

`persistence` contem adapter, models JPA, repository Spring Data e mapper de persistencia.

## Fluxos

Criacao do pedido:

```text
Cliente
→ order-service POST /orders
→ order-service consulta menu-service GET /products/{id}
→ order-service valida disponibilidade e preco
→ order-service salva pedido WAITING_PAYMENT
```

Pagamento do pedido:

```text
Cliente
→ order-service POST /orders/{id}/pay
→ order-service chama payment-service POST /payments
→ order-service atualiza pedido para PAID se o pagamento for APPROVED
```

Depois disso, o `payment-service` deve publicar o evento RabbitMQ para o `notification-service`.

## Endpoints

Criar pedido:

```http
POST /orders
```

Request:

```json
{
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ],
  "observation": "Sem cebola"
}
```

Response:

```json
{
  "id": 1,
  "status": "WAITING_PAYMENT",
  "observation": "Sem cebola",
  "totalAmount": 51.80,
  "correlationId": "abc123",
  "items": [
    {
      "id": 1,
      "productId": 1,
      "quantity": 2,
      "unitPrice": 25.90,
      "subtotal": 51.80
    }
  ]
}
```

Buscar pedido:

```http
GET /orders/{id}
```

Listar pedidos:

```http
GET /orders
```

Cancelar pedido:

```http
DELETE /orders/{id}
```

Pagar pedido:

```http
POST /orders/{id}/pay
```

Response:

```json
{
  "orderId": 1,
  "paymentStatus": "APPROVED"
}
```

Health check:

```http
GET /health
```

## Comunicacao HTTP

O servico usa `org.springframework.web.client.RestClient`, com timeout explicito.

Variaveis de ambiente:

```text
MENU_SERVICE_BASE_URL=http://localhost:8083
PAYMENT_SERVICE_BASE_URL=http://localhost:8082
HTTP_CLIENT_CONNECT_TIMEOUT=2s
HTTP_CLIENT_READ_TIMEOUT=5s
```

As chamadas para `menu-service` e `payment-service` usam Resilience4j com Retry e Circuit Breaker.

## Como Rodar com Docker Compose Geral

Na raiz do projeto:

```bash
docker compose up --build
```

Atualmente o Compose geral sobe:

- `postgres-order`
- `postgres-menu`
- `menu-service`
- `order-service`

Observacao: o endpoint `POST /orders/{id}/pay` depende do `payment-service`. Enquanto ele nao estiver implementado/subido, a criacao, busca, listagem e cancelamento de pedidos funcionam; o pagamento retorna erro controlado se o `payment-service` estiver indisponivel.

## Como Subir Apenas o Banco do Order Service

Dentro da pasta do servico:

```bash
cd order-service
docker compose up -d
```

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

## Validacao

Execute os testes:

```bash
mvn test
```

Valide o empacotamento:

```bash
mvn clean package -DskipTests
```
