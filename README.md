# Event Ledger API

A small [Palantir Conjure](https://palantir.github.io/conjure/) API definition for an event ledger, with generated Java, TypeScript, and Python bindings.

> This repository is an initial starting point for learning and experimenting with Palantir Conjure and event-oriented API design. It is not production-ready software. Its scope is intentionally limited to an API contract and generated bindings.

## What is an event ledger?

An event ledger stores immutable events in named streams. Each event belongs to one stream and has a position in that stream. Applications can use a ledger contract to append events and read them back in order.

## Goals

- Explore Conjure's YAML contract format and generated client and server bindings.
- Define a compact API for appending events and querying streams.
- Keep the contract separate from any implementation or persistence layer.

## Technology

- Java 21 and Gradle wrapper
- Palantir Conjure
- Generated Java, TypeScript, and Python source

## Contract and generated output

The API source is `src/main/conjure/event-ledger-api.yml`. Generated files in `output/` are produced from this contract using the official Conjure CLI and language generators. Do not edit generated files by hand.

```text
src/main/conjure/event-ledger-api.yml  Conjure source contract
output/event-ledger-api.conjure.json   Compiled Conjure IR
output/java/objects/                   Java data types and errors
output/java/undertow/                  Java Undertow server interfaces
output/java/dialogue/                  Java Dialogue client interfaces
output/typescript/                     TypeScript bindings
output/python/                         Python bindings
```

The generated Java server bindings use Undertow. The Dialogue bindings are client interfaces. They are generated API bindings, not a running server or client application.

## API

All routes use the `/api` prefix.

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/api/streams/{streamId}/events` | Append an event. Send an `Idempotency-Key` header and a JSON request body containing `payload`. |
| `GET` | `/api/events/{eventId}` | Retrieve an event by ID. |
| `GET` | `/api/streams/{streamId}/events?pageSize=25&pageToken=...` | List a page of events in ascending stream position. `pageToken` is optional. |
| `GET` | `/api/streams/{streamId}/position` | Retrieve the stream's latest position. |

Example append request:

```http
POST /api/streams/orders/events
Idempotency-Key: order-created-001
Content-Type: application/json

{
  "payload": {
    "type": "OrderCreated",
    "orderId": "order-123"
  }
}
```

The contract defines `Event`, `EventId`, `StreamId`, `AppendEventRequest`, `StreamPosition`, and `EventPage`, along with errors for missing events, conflicting idempotency keys, and invalid page tokens.

## Generate the bindings

Install Java 21 and download the Conjure CLI plus the Java, TypeScript, and Python generators from Maven Central. Extract each distribution and set `CONJURE_CLI_HOME`, `CONJURE_JAVA_HOME`, `CONJURE_TYPESCRIPT_HOME`, and `CONJURE_PYTHON_HOME` to their extracted directories.

Compile the contract to IR:

```bash
java -cp "$CONJURE_CLI_HOME/lib/*" \
  com.palantir.conjure.cli.ConjureCli compile \
  src/main/conjure/event-ledger-api.yml output/event-ledger-api.conjure.json
```

Generate Java outputs. Each Java project type is a separate generator invocation:

```bash
java -cp "$CONJURE_JAVA_HOME/lib/*" \
  com.palantir.conjure.java.cli.ConjureJavaCli generate \
  --objects --strictObjects --useImmutableBytes \
  output/event-ledger-api.conjure.json output/java/objects

java -cp "$CONJURE_JAVA_HOME/lib/*" \
  com.palantir.conjure.java.cli.ConjureJavaCli generate \
  --undertow --jakartaPackages --strictObjects --useImmutableBytes \
  output/event-ledger-api.conjure.json output/java/undertow

java -cp "$CONJURE_JAVA_HOME/lib/*" \
  com.palantir.conjure.java.cli.ConjureJavaCli generate \
  --dialogue --strictObjects --useImmutableBytes \
  output/event-ledger-api.conjure.json output/java/dialogue
```

Generate TypeScript and Python:

```bash
"$CONJURE_TYPESCRIPT_HOME/bin/conjure-typescript" generate \
  --rawSource --readonlyInterfaces \
  output/event-ledger-api.conjure.json output/typescript

java -cp "$CONJURE_PYTHON_HOME/lib/*" \
  com.palantir.conjure.python.cli.ConjurePythonCli generate \
  --rawSource --packageName event_ledger_api --packageVersion 0.1.0 \
  output/event-ledger-api.conjure.json output/python
```

Generator versions used for the checked-in output: Conjure CLI `4.51.0`, Conjure Java `8.46.0`, Conjure TypeScript `5.11.0`, and Conjure Python `4.20.0`.

## Build check

With Java 21 installed, run:

```bash
./gradlew build
```

This checks the Gradle Java project setup. The repository currently has no handwritten Java implementation or tests.

## Structure

```text
.
├── build.gradle
├── settings.gradle
├── src/main/conjure/event-ledger-api.yml
└── output/
    ├── event-ledger-api.conjure.json
    ├── java/
    ├── python/
    └── typescript/
```

## Limitations

- No application server or event-storage implementation is included.
- There is no PostgreSQL schema, transaction handling, idempotency enforcement, or runtime validation.
- The Gradle build does not compile or test generated language outputs.
- No integration or unit tests are included because this repository contains a contract and generated bindings only.

## Future exploration

Possible next steps include implementing a service against the generated interface, adding persistent storage and transaction tests, and adding generated-client usage examples.
