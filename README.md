# Sistema de Pedidos com Microsserviços

Projeto desenvolvido no curso Full Stack Java da EBAC. Um sistema de pedidos dividido em cinco microsserviços que se comunicam por HTTP e por mensagens com Kafka, cada um com a sua própria responsabilidade.

**Stack:** Java 25, Spring Boot 4.2.0, Maven, Spring Kafka, Spring Data MongoDB, H2, Resilience4j (Circuit Breaker), Spring Boot Actuator, Lombok e Docker.

## Arquitetura

| Serviço | Porta | Banco | Responsabilidade |
|---|---|---|---|
| `product.service` | 8081 | H2 | Cadastro e consulta de produtos |
| `customer.service` | 8082 | H2 | Cadastro e consulta de clientes |
| `order.service` | 8083 | sem banco | Recebe o pedido, consulta produto e cliente e publica no Kafka |
| `processing.service` | 8084 | MongoDB | Consome os pedidos do Kafka, salva no Mongo, lista e atualiza o status |
| `print.service` | 8085 | sem banco | Consome os pedidos do Kafka e imprime no console |

Cada serviço tem o seu próprio banco, sem tabelas ou chaves compartilhadas. O `order.service` guarda apenas o `clienteId` e o `produtoId` dentro do pedido, sem relacionamento entre bancos.

## Fluxo de um pedido

1. O cliente envia `POST /orders` para o `order.service`.
2. O `order.service` valida a quantidade e consulta o `customer.service` e o `product.service`, cada chamada protegida por um Circuit Breaker com fallback.
3. Com os dados, ele monta o pedido (status `CRIADO`) e publica no tópico `pedidos` do Kafka.
4. O `processing.service` consome a mensagem e salva o pedido no MongoDB (banco `processingdb`).
5. O `print.service` consome a mesma mensagem, em outro grupo de consumidores (`print-group`), e imprime o pedido no console.

```
                        ┌──> product.service (H2)
POST /orders ──> order.service ──> customer.service (H2)
                        │
                        └──> Kafka (tópico "pedidos")
                                   ├──> processing.service ──> MongoDB
                                   └──> print.service ──> console
```

## Como rodar

**Pré-requisitos:** Java 25, Maven e Docker Desktop.

1. Suba o Kafka e o MongoDB na raiz do repositório:

   ```
   docker compose up -d
   ```

   O Kafka fica na porta `9092` e o MongoDB na `27018` do computador (porta interna `27017`). A porta 27018 evita conflito com um MongoDB instalado localmente.

2. Suba os cinco serviços, cada um na sua pasta (pela IDE ou com `./mvnw spring-boot:run`). Uma ordem simples: `product.service`, `customer.service`, `processing.service`, `print.service` e por último `order.service`.

3. Os bancos H2 são em memória e zeram a cada reinício. Antes de criar um pedido, cadastre um produto e um cliente.

## Endpoints

**product.service (8081)**
- `POST /produtos` cadastra um produto
- `GET /produtos/{id}` busca um produto (404 se não existir)

**customer.service (8082)**
- `POST /clientes` cadastra um cliente
- `GET /clientes/{id}` busca um cliente (404 se não existir)
- `GET /clientes` lista os clientes

**order.service (8083)**
- `POST /orders` cria um pedido

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2
}
```

**processing.service (8084)**
- `GET /pedidos` lista os pedidos salvos no MongoDB
- `PATCH /pedidos/{id}/status` atualiza o status de um pedido

```json
{
  "status": "PROCESSADO"
}
```

**Actuator (todos os serviços):** `GET /actuator/health` mostra o estado de cada componente (disco, banco, etc.).

## Tratamento de erros

| Situação | Resposta |
|---|---|
| Produto, cliente ou pedido não encontrado | 404 com mensagem |
| Quantidade do pedido nula ou menor ou igual a zero | 400 com mensagem |
| Produto ou cliente fora do ar (Circuit Breaker aberto) | 503 com mensagem |
| Kafka fora do ar ao publicar o pedido | 503 com mensagem (a espera máxima é de 5 segundos) |

## Requisitos do exercício atendidos

- Mais de quatro microsserviços independentes
- Banco isolado por serviço (H2 e MongoDB)
- Circuit Breaker com fallback nas chamadas do `order.service`
- Comunicação assíncrona com Kafka (producer no `order.service`, consumers no `processing.service` e no `print.service`)
- Persistência dos pedidos no MongoDB
- Listagem e atualização de status de pedidos
- Exceções customizadas com handlers globais
- Actuator em todos os serviços

**Fora do escopo (opcionais):** Eureka, Zipkin e Docker completo dos serviços.

## Autor

Vitor G. Couto
