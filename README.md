# RegimeBridge — ARI Execution Layer

**RegimeBridge** is an execution-layer enhancement for **Adaptive Regime Intelligence (ARI)**. It consumes **ARI calibration output** (CSV) and runs a distributed booking pipeline via RabbitMQ.

> Calibration defines the regime posture; RegimeBridge operationalizes it into per-symbol booked outcomes.

This project implements calibration output → RabbitMQ → execution workers using two Spring Boot applications with queue-based load balancing and no Docker dependency.

## What it does

- Reads a CSV input file in `file-processor-app`
- Parses first line as decision: `Buy`, `Sell`, or `Hold`
- Parses next lines as `Symbol,Bid,Ask`
- Sends one JSON message per row to RabbitMQ queue `trade.requests`
- Supports multiple booking service instances using RabbitMQ competing consumers (load balanced)
- Pricing rule:
  - `BUY`: book at `min(ask, bid) - 0.03`
  - `SELL`: book at `max(bid, ask) + 0.03`
  - `HOLD`: no booking, skipped response
- Producer receives and logs booking response for each symbol

## Project structure

- `file-processor-app`: CSV reader and RabbitMQ publisher
- `booking-service-app`: RabbitMQ consumer and booking engine
- `sample-data/input.csv`: sample input file

## Prerequisites

- Java 17+
- Maven 3.9+

## Run

1. Start booking service instance #1 on port 8081:

```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --app.request-queue=trade.requests"
```

2. Start booking service instance #2 (new terminal, same command):

```bash
cd booking-service-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --app.request-queue=trade.requests"
```

3. Start file processor (third terminal):

```bash
cd file-processor-app
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.rabbitmq.host=localhost --spring.rabbitmq.port=5672 --app.request-queue=trade.requests"
```

Both B instances consume from the same queue. RabbitMQ dispatches messages across instances (competing consumers), which gives load balancing without direct HTTP routing.

## Input format

Example (`sample-data/input.csv`):

```text
decision: Buy
AAPL,189.12,189.20
MSFT,427.34,427.48
TSLA,179.85,180.01
```

## Override input file

You can pass a different file path at startup:

```bash
cd file-processor-app
mvn spring-boot:run -Dspring-boot.run.arguments="--app.input-file=/absolute/path/to/your.csv"
```

## RabbitMQ requirement (no Docker)

Install and run RabbitMQ directly on your machine (or use an existing remote RabbitMQ server), then keep `spring.rabbitmq.*` pointing to that host/port.
