# File Processor App

Spring Boot producer application that reads CSV and sends one trade message per row to RabbitMQ.

## Purpose

- Reads input file (default: `../sample-data/input.csv`)
- Parses first line as `decision: Buy|Sell|Hold`
- Parses each next line as `Symbol,Bid,Ask`
- Sends request to queue `trade.requests`
- Waits for response from booking service and logs result

## Prerequisites

- Java 17+
- Maven 3.9+
- RabbitMQ running and reachable

## Run configuration

From project root:

```bash
cd file-processor-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --spring.rabbitmq.username=guest --spring.rabbitmq.password=guest --app.request-queue=trade.requests --app.input-file=../sample-data/input.csv --app.price-offset=0.03"
```

## Useful overrides

- Change input file:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--app.input-file=/absolute/path/to/input.csv"
```

- Change RabbitMQ host:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=<host> --spring.rabbitmq.port=5672"
```
