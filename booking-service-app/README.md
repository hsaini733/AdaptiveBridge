# Booking Service App (Application B)

Spring Boot consumer application that listens on RabbitMQ queue `trade.requests`, processes trade requests, and returns booking responses.

## Purpose

- Consumes trade requests from queue
- Books 1 share according to decision:
  - `BUY` -> `min(ask, bid) - 0.03`
  - `SELL` -> `max(bid, ask) + 0.03`
  - `HOLD` -> skip booking
- Sends response back to requester

## Prerequisites

- Java 17+
- Maven 3.9+
- RabbitMQ running and reachable

## Run configuration (single instance)

From project root:

```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --spring.rabbitmq.username=guest --spring.rabbitmq.password=guest --app.request-queue=trade.requests"
```

## Run configuration (multiple B instances with load balancing)

Start each instance in a separate terminal using the same command:

Terminal 1:
```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --spring.rabbitmq.username=guest --spring.rabbitmq.password=guest --app.request-queue=trade.requests"
```

Terminal 2:
```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --spring.rabbitmq.username=guest --spring.rabbitmq.password=guest --app.request-queue=trade.requests"
```

Terminal 3 (optional):
```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --spring.rabbitmq.username=guest --spring.rabbitmq.password=guest --app.request-queue=trade.requests"
```

RabbitMQ distributes messages across active consumers (competing consumers), which provides load balancing.
