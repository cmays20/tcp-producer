# TCP Producer

A Quarkus application that sends TCP messages to a remote consumer at a one-second interval. Built for testing TCP connectivity through MetalLB — the producer runs outside the Kubernetes cluster while the corresponding consumer runs inside it.

Each tick opens a new TCP connection, sends a timestamped message, and closes the socket. This connect-per-message pattern ensures every send goes through MetalLB's routing decision, making it easy to observe load balancer behavior and detect connectivity issues.

## Output

Successful sends print to stdout:

```
[SUCCESS] Sent: Message #1 at 2026-08-12T14:00:01 -> 192.168.1.100:9000
```

Failed sends print the error:

```
[FAILURE] Could not send: Message #2 at 2026-08-12T14:00:02 -> 192.168.1.100:9000 | Connection refused
```

## Configuration

| Environment Variable | Description                          | Default     |
|----------------------|--------------------------------------|-------------|
| `TCP_HOST`           | IP address or hostname of the consumer | `localhost` |
| `TCP_PORT`           | Port the consumer is listening on      | `9000`      |

## Prerequisites

- Java 17+

## Running

### Dev mode

```bash
TCP_HOST=192.168.1.100 TCP_PORT=9000 ./mvnw quarkus:dev
```

### Packaged JAR

```bash
./mvnw package
TCP_HOST=192.168.1.100 TCP_PORT=9000 java -jar target/quarkus-app/quarkus-run.jar
```
