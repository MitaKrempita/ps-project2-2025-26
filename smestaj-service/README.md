# smestaj-service

Mikroservis za smestajne jedinice u sklopu EcoTravel projekta.

Stack: Spring Boot 3.4 + Kotlin, H2 in-memory, Spring Data JPA, springdoc za swagger.
Port: 8087.

## Sta radi

Drzi smestajne jedinice (Unit), njihove adrese, pogodnosti (Facility), sezonske cene (PriceTier) i kalendar blokiranih datuma (AvailabilityCalendar). Glavna fora je `calculate-price` endpoint koji racuna koliko kosta boravak za zadati period - uzima baznu cenu, gleda da li upada u neki sezonski rang pa mnozi sa multiplikatorom, i dodaje extra za pogodnosti koje jedinica ima.

Filtriranje po gradu / tipu / max ceni ide kroz `/units/search`.

## Endpointi

Units (`/units`):
- GET `/units` - sve jedinice
- GET `/units/search?city=&unitType=&maxPrice=` - filter
- GET `/units/{id}`
- GET `/units/{id}/calculate-price?checkIn=&checkOut=` - kalkulacija cene
- POST `/units`
- PUT `/units/{id}`
- DELETE `/units/{id}`

Facilities - standardni CRUD na `/facilities`.

PriceTier - GET/POST/DELETE na `/units/{unitId}/price-tiers`.

Dostupnost - GET/POST/DELETE na `/units/{unitId}/availability` (POST blokira, DELETE oslobadja).

## Pokretanje

```
cd smestaj-service
./gradlew bootRun
```

Swagger: http://localhost:8087/swagger-ui.html
H2: http://localhost:8087/h2-console (jdbc url `jdbc:h2:mem:smestajdb`, user/1234)

## Docker

Pokretanje celog sistema iz korena projekta:

```
docker-compose up --build
```

U Docker okruzenju servis koristi PostgreSQL (`postgres-smestaj`) umesto H2. Konfiguracija se preuzima preko env varijabli - nije potrebno menjati `application.properties`. Podaci se cuvaju u volumenu `smestaj-db-data` i preziveljavaju restart kontejnera.

Env varijable koje docker-compose postavlja:

| Varijabla | Vrednost |
|-----------|----------|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://postgres-smestaj:5432/smestajdb` |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `update` |
| `SPRING_SQL_INIT_MODE` | `always` |
| `BOOKING_SERVICE_URL` | `http://bookings-service:8082` |
| `SPRING_RABBITMQ_HOST` | `rabbitmq` |
| `SPRING_RABBITMQ_USERNAME` | `ecotravel` |
| `SPRING_RABBITMQ_PASSWORD` | `ecotravel123` |

Adminer (DB admin) dostupan na `http://localhost:8090` - server: `postgres-smestaj`, baza: `smestajdb`.

## Asinhrona komunikacija (RabbitMQ)

Servis koristi RabbitMQ exchange `ecotravel.exchange` (topic) za event-driven komunikaciju sa ostatkom sistema.

### Sta publuje

| Routing key | Kada |
|-------------|------|
| `unit.created` | Nakon uspesnog kreiranja smestajne jedinice (POST /units) |
| `unit.deleted` | Nakon brisanja smestajne jedinice (DELETE /units/{id}) |

Ovi eventi su namenjeni servisima koji prate stanje jedinica (npr. booking-service).

### Sta konzumira

| Queue | Routing key | Akcija |
|-------|-------------|--------|
| `smestaj.workorder.scheduled.queue` | `workorder.scheduled` | Blokira datum u kalendaru dostupnosti (`reason = "Odrzavanje #<id>"`) |
| `smestaj.workorder.completed.queue` | `workorder.completed` | Uklanja blokadu datuma za taj nalog |
| `smestaj.workorder.cancelled.queue` | `workorder.cancelled` | Uklanja blokadu datuma za taj nalog |

Kada odrzavanje-service zakaže radni nalog, smestaj-service automatski blokira taj datum kako ne bi mogla da se doda rezervacija. Kad se nalog zavrsi ili otkaze, blokada se sklanja.

### Otpornost

Publisheri su obmotani try-catch blokom — HTTP zahtev ka ovom servisu ce uspeti cak i kad RabbitMQ nije dostupan, samo se event nece objaviti (warn u logu). Queue-ovi su durable, pa poruke prezivljavaju restart brokera. Retry je konfigurisan na 3 pokusaja sa intervalom od 1s.

RabbitMQ Management konzola dostupna na `http://localhost:15672` (user: ecotravel / ecotravel123).

## Observabilnost i skaliranje (Zadatak 3)

### Distribuirano tracovanje

Servis koristi Micrometer Tracing (Brave bridge). Gateway dodaje `X-B3-TraceId` i `X-B3-SpanId` na svaki zahtev, a servis ih automatski cita i ubacuje u MDC. Svaki log zapis u konzoli sadrzi `[traceId,spanId]` pa je moguce pratiti putanju konkretnog zahteva kroz logove vise servisa.

### Centralizovano logovanje (Loki)

Logovi se salju u Loki instancu (`http://loki:3100`) putem loki4j logback appendera. Svaki log zapis je obogacen labelama `app` (ime servisa), `host` i `level`. Ako Loki nije dostupan, appender baca upozorenje i nastavlja — servis ostaje potpuno funkcionalan.

### Grafana Dashboard

Dostupan na `http://localhost:3000` (admin/admin). Sadrzi:

**Loki vizuelizacije:**
- Stream svih logova smestaj-service i odrzavanje-service
- Broj gresaka i upozorenja u poslednjem satu (stat paneli)

**Poslovne vizuelizacije (iz PostgreSQL):**
- Broj smestajnih jedinica po gradu (bar chart)
- Prosecna cena po tipu smestaja (bar chart)
- Radni nalozi po statusu (pie chart)
- Radnici po specijalnosti (bar chart)
- Zadaci odrzavanja po procenjenom trajanju (tabela)

Dashboard se osvezava svakih 10 sekundi.

### Horizontalno skaliranje

Servis je projektovan kao stateless — nema lokalnog stanja, sve se cuva u PostgreSQL. Tri instance se pokrecu komandom:

```
docker compose up -d --scale smestaj-service=3
```

Gateway rutira na `http://smestaj-service:8087`, Docker DNS automatski distribuira zahteve po round-robin principu medu aktivnim instancama.

### Pokretanje sistema

```
./start.sh
```

Skripta vrsi ciscenje starih resursa, izgradnju i pokretanje sistema, i verifikaciju zdravlja svakog servisa pre nego sto se proglasi spreman.
