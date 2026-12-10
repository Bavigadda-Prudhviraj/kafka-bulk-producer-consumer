# ⚡ Kafka Bulk Producer / Consumer — Real-Time Wikimedia Stream

Two Spring Boot microservices that move a **live, high-volume event stream** through **Apache Kafka**. The producer subscribes to Wikimedia's real-time *recent changes* feed (hundreds of edits per second across all Wikipedia sites) and publishes every event to a Kafka topic. The consumer reads the topic in a consumer group and stores each event in **MongoDB**.

![Java 21](https://img.shields.io/badge/Java%2021-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-231F20?style=flat-square&logo=apachekafka&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=flat-square&logo=mongodb&logoColor=white)

## Architecture

```mermaid
flowchart LR
    wiki([Wikimedia<br/>recent-change stream<br/>Server-Sent Events]) -->|OkHttp EventSource| prod[Wiki-Producer<br/>Spring Boot]
    prod -->|KafkaTemplate| topic[[Kafka topic<br/>wikimedia_recentChange]]
    topic -->|@KafkaListener<br/>group: wiki-consumer-group| cons[Wiki-Consumer<br/>Spring Boot · :8081]
    cons --> mongo[(MongoDB<br/>wikiconsumer)]
```

## How it works

1. **Producer** (`Wiki-Producer`) opens a long-lived Server-Sent Events connection to `stream.wikimedia.org` with an OkHttp `EventSource`. Each event goes to `WikimediaChangesHandler.onMessage()`, which publishes it with `KafkaTemplate`.
2. **Topic** `wikimedia_recentChange` is created at startup by a `NewTopic` bean (`KafkaTopicConfig`).
3. **Consumer** (`wiki-consumer`) listens as part of `wiki-consumer-group`, starting from the earliest offset, and saves each event as a `WikimediaData` document through a Spring Data MongoDB repository.

The two services are fully decoupled: either side can be scaled, restarted or replaced without the other noticing, which is the core idea of event-driven microservices.

## Run it

**Prerequisites:** Java 21, Maven, a Kafka broker on `localhost:9092` and MongoDB on `localhost:27017`.

```bash
# 1. Start Kafka + MongoDB (for example with Docker)
docker run -d --name kafka -p 9092:9092 apache/kafka:latest
docker run -d --name mongo -p 27017:27017 mongo

# 2. Start the consumer
cd wiki-consumer && mvn spring-boot:run

# 3. Start the producer (in another terminal)
cd Wiki-Producer && mvn spring-boot:run
```

Watch the producer log `onMessage()` for each edit, and see documents arriving in the `wikiconsumer` database.

## Project structure

```
Wiki-Producer/   config/KafkaTopicConfig · eventHandler/WikimediaChangesHandler · producer/WikimediaChangesProducer
wiki-consumer/   consumer/KafkaDataConsumer · entity/WikimediaData · repository/WikimediaDataRepository
```

---

Built by **[Bavigadda Prudhviraj](https://github.com/Bavigadda-Prudhviraj)** · [Portfolio](https://bavigadda-prudhviraj.netlify.app) · More on Kafka: [Kafka & Event-Driven Architecture Notes](https://github.com/Bavigadda-Prudhviraj/kafka-event-driven-architecture-notes)
