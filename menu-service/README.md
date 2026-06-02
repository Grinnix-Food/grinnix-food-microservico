# Menu Service

Microsservico responsavel pelo cardapio da lanchonete. Ele implementa o CRUD de produtos, controle de disponibilidade e controle de precos.

- Porta: `8083`
- Banco: `postgres-menu`
- Banco local no Compose: `menu_db`
- Usuario: `menu_user`
- Porta local do Postgres: `5434`

## Arquitetura

O servico segue arquitetura hexagonal:

```text
src/main/java/br/com/lanchonete/menu
├── core
├── domain
├── business
├── httpresources
└── persistence
```

`core/business/product` contem as interfaces dos casos de uso:

- `CreateProductUseCase`
- `FindProductByIdUseCase`
- `FindProductsUseCase`
- `UpdateProductUseCase`
- `DeleteProductUseCase`

`core/persistence/product` contem a porta de persistencia:

- `ProductPersistencePort`

`business/product` contem as implementacoes dos casos de uso e validacoes de negocio.

`domain/product` contem a entidade de dominio `Product`.

`domain/exceptions/product` contem excecoes especificas de produto.

`httpresources` contem controller, DTOs, mapper HTTP e handler global de excecoes.

`persistence` contem adapter, model JPA, repository Spring Data e mapper de persistencia.

Este servico nao possui camada `messaging`, porque nao publica nem consome eventos RabbitMQ.

## Endpoints

Criar produto:

```http
POST /products
```

Request:

```json
{
  "name": "Hamburguer",
  "price": 25.90,
  "available": true
}
```

Response:

```json
{
  "id": 1,
  "name": "Hamburguer",
  "price": 25.90,
  "available": true
}
```

Buscar produto:

```http
GET /products/{id}
```

Listar produtos:

```http
GET /products
```

Atualizar produto:

```http
PUT /products/{id}
```

Request:

```json
{
  "name": "Hamburguer",
  "price": 27.90,
  "available": true
}
```

Remover produto:

```http
DELETE /products/{id}
```

Health check:

```http
GET /health
```

## Como Rodar com Docker Compose Geral

Na raiz do projeto, suba o PostgreSQL e o `menu-service`:

```bash
docker compose up --build
```

Servicos expostos:

- Aplicacao: `http://localhost:8083`
- PostgreSQL: `localhost:5434`

Health check:

```bash
curl http://localhost:8083/health
```

Para parar:

```bash
docker compose down
```

Para parar e remover o volume do banco:

```bash
docker compose down -v
```

## Como Subir Apenas o Banco do Menu Service

O `menu-service` tambem possui um `docker-compose.yml` proprio para subir apenas o PostgreSQL necessario para desenvolvimento local.

Dentro da pasta do servico:

```bash
cd menu-service
docker compose up -d
```

Esse comando sobe:

- `postgres-menu`
- banco `menu_db`
- usuario `menu_user`
- porta local `5434`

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

Suba o PostgreSQL com o Compose local do servico:

```bash
docker compose up -d
```

Rode a aplicacao:

```bash
mvn spring-boot:run
```

A aplicacao ficara disponivel em:

```text
http://localhost:8083
```

## Como Rodar Somente com Docker

Construa a imagem:

```bash
docker build -t menu-service .
```

Se o PostgreSQL estiver em outro container, crie uma rede:

```bash
docker network create lanchonete-network
docker network connect lanchonete-network postgres-menu
```

Rode o servico:

```bash
docker run --name menu-service \
  --network lanchonete-network \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres-menu:5432/menu_db \
  -e SPRING_DATASOURCE_USERNAME=menu_user \
  -e SPRING_DATASOURCE_PASSWORD=menu_password \
  -p 8083:8083 \
  menu-service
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

No estado atual, o modulo compila com sucesso. Ainda nao ha testes automatizados criados para o `menu-service`.

## Banco de Dados

O servico usa Spring Data JPA com PostgreSQL. A configuracao padrao esta em `src/main/resources/application.yml`:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5434/menu_db
SPRING_DATASOURCE_USERNAME=menu_user
SPRING_DATASOURCE_PASSWORD=menu_password
```

No Docker Compose, a URL e sobrescrita para:

```text
jdbc:postgresql://postgres-menu:5432/menu_db
```
