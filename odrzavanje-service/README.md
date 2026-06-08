# odrzavanje-service

Drugi mikroservis iz prvog dela projekta - prati odrzavanje smestajnih objekata.

Spring Boot 3.4 / Kotlin, H2, JPA. Port 8088.

## Sta je unutra

- Worker - radnik sa specijalnoscu (elektricar, higijenicar, vodoinstalater...)
- MaintenanceTask - tip zadatka sa procenjenim trajanjem u minutima
- WorkOrder - radni nalog (unit + worker + task), status ide PENDING -> IN_PROGRESS -> COMPLETED (ili PENDING/IN_PROGRESS -> CANCELLED)
- MaintenanceLog - istorija, upisuje se automatski kad nalog predje u COMPLETED

`unitId` na WorkOrder i MaintenanceLog je samo referenca na smestajnu jedinicu iz smestaj-service, nema JPA relacije jer su odvojeni servisi.

Zanimljiv endpoint je `/workers/{id}/workload` - sabira procenjena trajanja svih aktivnih naloga radnika, korisno za kalkulaciju koliko mu jos posla stoji.

## Endpointi

Workers (`/workers`):
- GET `/workers` (opcioni filter `?speciality=...`)
- GET `/workers/{id}`
- GET `/workers/{id}/workload`
- POST / PUT / DELETE - standardno

Maintenance tasks (`/maintenance-tasks`) - CRUD.

Work orders (`/work-orders`):
- GET `/work-orders` (filter `?status=PENDING`)
- GET `/work-orders/{id}`
- GET `/work-orders/unit/{unitId}` i `/work-orders/unit/{unitId}/active`
- POST `/work-orders`
- PATCH `/work-orders/{id}/status?status=IN_PROGRESS` - menjanje statusa (proverava dozvoljene prelaze)
- DELETE `/work-orders/{id}`

Maintenance logs - GET `/maintenance-logs` i GET `/maintenance-logs/unit/{unitId}`.

## Pokretanje

```
cd odrzavanje-service
./gradlew bootRun
```

Swagger: http://localhost:8088/swagger-ui.html
H2 konzola na `/h2-console` (jdbc `jdbc:h2:mem:odrzavanjedb`, user/1234).

## Docker

Pokretanje celog sistema iz korena projekta:

```
docker-compose up --build
```

U Docker okruzenju servis koristi PostgreSQL (`postgres-odrzavanje`) umesto H2. Konfiguracija se preuzima preko env varijabli. Podaci se cuvaju u volumenu `odrzavanje-db-data` i preziveljavaju restart kontejnera.

Env varijable koje docker-compose postavlja:

| Varijabla | Vrednost |
|-----------|----------|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://postgres-odrzavanje:5432/odrzavanjedb` |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `update` |
| `SPRING_SQL_INIT_MODE` | `always` |
| `UNIT_SERVICE_URL` | `http://smestaj-service:8087` |
| `BOOKING_SERVICE_URL` | `http://bookings-service:8082` |

Adminer (DB admin) dostupan na `http://localhost:8090` - server: `postgres-odrzavanje`, baza: `odrzavanjedb`.

## Asinhrona komunikacija (RabbitMQ)

Servis koristi RabbitMQ exchange `ecotravel.exchange` (topic) za event-driven komunikaciju.

### Sta publuje

| Routing key | Kada |
|-------------|------|
| `workorder.scheduled` | Nakon kreiranja radnog naloga (POST /work-orders) |
| `workorder.completed` | Kad nalog predje u status COMPLETED |
| `workorder.cancelled` | Kad nalog predje u status CANCELLED |

### Sta konzumira

| Queue | Routing key | Akcija |
|-------|-------------|--------|
| `odrzavanje.unit.deleted.queue` | `unit.deleted` | Otkazuje sve aktivne naloge (PENDING/IN_PROGRESS) za obrisanu jedinicu |

Kad smestaj-service obrise jedinicu, odrzavanje-service automatski postavlja status svih njenih otvorenih naloga na CANCELLED.

### Otpornost

Publisheri su obmotani try-catch blokom — REST poziv ka ovom servisu ce uspeti cak i kad RabbitMQ nije dostupan. Queue-ovi su durable, retry je konfigurisan na 3 pokusaja sa intervalom od 1s.

RabbitMQ Management konzola dostupna na `http://localhost:15672` (user: ecotravel / ecotravel123).

## Observabilnost i skaliranje (Zadatak 3)

### Distribuirano tracovanje

Servis koristi Micrometer Tracing (Brave bridge). Gateway propagira `X-B3-TraceId` i `X-B3-SpanId` headere, a servis ih automatski cita i upisuje u MDC. Svaki log red sadrzi `[traceId,spanId]` u formatu koji omogucava korelaciju logova vise servisa za isti zahtev.

### Centralizovano logovanje (Loki)

Logovi se isporucuju u Loki (`http://loki:3100`) putem loki4j logback appendera. Appender je konfigurisan sa timeout-om od 5s i nece blokirati aplikaciju ako Loki nije dostupan.

### Horizontalno skaliranje smestaj-service

Servis za smestaj moze se skalirati na 3 instance:

```
docker compose up -d --scale smestaj-service=3
```

Odrzavanje-service komunicira sa smestaj-service putem RabbitMQ (asinhrono), pa skaliranje smestaj-service nema uticaja na odrzavanje-service. Odrzavanje-service sam po sebi je takodje stateless i moze biti skaliran na isti nacin.

### Pokretanje sistema

```
./start.sh
```
