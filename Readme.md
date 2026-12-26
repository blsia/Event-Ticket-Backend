# Event-Ticket-Platform

Backend Spring Boot (Java 27) untuk platform tiket event. Arsitektur mengikuti `Modular.md`.

## Day 1
- Struktur **Pragmatic Feature-Based Monolith**: `common`, `user`, `event`, `ticket` (tiap domain punya `domain`, `repository`, `service`, `web`).
- Package lowercase `com.example.eventticketplatform`; `EventStatus` di `event.domain`, `User` di `user.domain`.
- Entitas JPA & relasi lintas domain (`@ManyToOne` LAZY): `Event`–`User`/`TicketType`, `TicketType`–`Event`, `Ticket`–`TicketType`/`User`, `QrCode`/`TicketValidation`–`Ticket`, join table user–event.
- Setup: Maven, Spring Data JPA, Security, PostgreSQL/H2, `docker-compose.yaml` (Postgres, Keycloak, Adminer).
- Build `./mvnw -q -DskipTests compile` sukses. Belum ada endpoint/service/repository.
