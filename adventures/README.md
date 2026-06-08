# Adventures Mikroservis

## Tehnicke specifikacije

| Stavka | Vrednost |
|---|---|
| Java verzija | 22 |
| Spring Boot | 3.2.4 |
| Spring Cloud | 2023.0.0 |
| Baza podataka | H2 (in-memory) |
| Build alat | Maven |
| **Port** | **8084** |

### Kljucne zavisnosti

- `spring-boot-starter-web` — REST API
- `spring-boot-starter-data-jpa` — JPA/Hibernate ORM
- `spring-boot-starter-validation` — validacija ulaznih podataka
- `spring-boot-starter-actuator` — health i monitoring endpointi
- `spring-cloud-starter-config` — podrska za Config Server
- `spring-cloud-starter-openfeign` — meduservisna komunikacija (pozivi ka Guides servisu)
- `resilience4j-spring-boot3` — circuit breaker, retry, rate limiter
- `springdoc-openapi-starter-webmvc-ui` — Swagger/OpenAPI dokumentacija
- `lombok` — redukcija boilerplate koda
- `h2` — in-memory relaciona baza podataka

---

## Opis poslovne logike

Adventures mikroservis upravlja avanturistickim aktivnostima koje organizuju vodicevi. Servis pokriva sledece domene:

- **Adventures** — kreiranje, azuriranje, brisanje i pretraga avantura. Svaka avantura ima naziv, opis, nivo tezine (`EASY`, `MEDIUM`, `HARD`) i osnovnu cenu.
  - Naziv mora imati najmanje 5 karaktera
  - Opis mora imati najmanje 10 karaktera
  - Cena mora biti veca od 0
  - Avanture nivoa `HARD` zahtevaju cenu >= 50
- **TimeSlots** — termini dostupni za rezervaciju konkretne avanture; slot se moze rezervisati samo ako nije popunjen i ako se jos nije desio.
- **AdventureCategories** — kategorizacija avantura (npr. planinarenje, ronjenje).
- **GearRequirements** — obavezna i opcionalna oprema za avanture.
- **AdventureReviews** — recenzije i ocene korisnika.

Servis komunicira sa **Guides mikroservisom** putem Feign klijenta (`http://localhost:8085/api/guides`) i primenjuje obrasce otpornosti kako bi se gracefully degradirao u slucaju nedostupnosti tog servisa.

### Obrasci otpornosti

| Obrazac | Naziv instance | Konfiguracija |
|---|---|---|
| Circuit Breaker | `guideService` | Prozor: 10, prag gresaka: 50%, cekanje u otvorenom stanju: 10s, poluotvoreno: 3 poziva |
| Retry | `guideRetry` | Maks. pokusaji: 3, cekanje: 2s |
| Rate Limiter | `createAdventure` | 3 zahteva / 60s |
| Rate Limiter | `adventureBooking` | 5 zahteva / 60s |

---

## Implementirani endpointi

### AdventuresController — `/api/adventures`

| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/api/adventures` | Vraca listu svih avantura |
| POST | `/api/adventures` | Kreira novu avantuру (validira naslov, opis, cenu i nivo tezine) |
| PUT | `/api/adventures/{id}` | Azurira podatke o postojecoj avanturi |
| DELETE | `/api/adventures/{id}` | Brise avantuру po ID-ju |
| GET | `/api/adventures/by-guide/{guideId}` | Vraca sve avanture vezane za zadatog vodica |
| GET | `/api/adventures/filter/price?maxPrice={price}` | Filtrira avanture po maksimalnoj ceni |
| GET | `/api/adventures/filter/difficulty?difficulty={level}` | Filtrira avanture po nivou tezine (`EASY`, `MEDIUM`, `HARD`) |
| GET | `/api/adventures/{id}/details` | Vraca kompletan prikaz avanture (kategorija, termini, oprema, recenzije) |
| GET | `/api/adventures/guide/{id}/profile` | Vraca profil vodica pozivom Guides servisa (sa circuit breaker fallback-om) |
| GET | `/api/adventures/guide/{id}/stats` | Vraca statistike vodica pozivom Guides servisa (sa circuit breaker fallback-om) |

### TimeSlotsController — `/api/timeslots`

| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/api/timeslots` | Vraca sve dostupne termine (popunjenost < maksimum) |
| GET | `/api/timeslots/{id}` | Vraca termine za avantuру sa zadatim ID-jem |
| POST | `/api/timeslots/{id}/book` | Rezervise termin — validira dostupnost i vreme odrzavanja |

> Napomena: Kontroleri za `AdventureCategories`, `AdventureReviews` i `GearRequirements` su inicijalizovani ali trenutno nemaju implementirane endpointe.

---

## Mrezni port

Servis operise na portu **`8084`**.

Konfiguracija se ucitava sa Config Servera pri pokretanju. Relevantna datoteka:
`ConfigService/src/main/resources/config/adventures-service.properties`

| Resurs | URL |
|---|---|
| Swagger UI | http://localhost:8084/swagger-ui.html |
| H2 konzola | http://localhost:8084/h2-console |
| Health check | http://localhost:8084/actuator/health |
| Circuit breakers | http://localhost:8084/actuator/circuitbreakers |
| Rate limiters | http://localhost:8084/actuator/ratelimiters |

---

## Lokalno pokretanje i testiranje

### Preduslovi

- JDK 22+
- Maven 3.9+
- Pokrenuti **Config Server** (port `8888`) pre pokretanja ovog servisa

### Redosled pokretanja

Config Server mora biti pokrenut prvi jer ostali servisi ucitavaju konfiguraciju sa njega pri startu.

```bash
# 1. Pokrenuti Config Server
cd ConfigService
mvn spring-boot:run

# 2. Pokrenuti Adventures servis
cd adventures
mvn spring-boot:run
```

Alternativno iz IDE (IntelliJ IDEA / Eclipse):
1. Importovati projekat kao Maven projekat
2. Pokrenuti `Main.java` iz `ConfigService` modula
3. Pokrenuti `Main.java` iz `adventures` modula

### Provera uspesnog pokretanja

```bash
curl http://localhost:8084/actuator/health
```

Ocekivani odgovor: `{"status":"UP"}`

### Primeri testiranja endpointa

#### Dobaviti sve avanture
```bash
curl -X GET http://localhost:8084/api/adventures
```

#### Kreirati novu avantuру
```bash
curl -X POST http://localhost:8084/api/adventures \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Tara planina",
    "description": "Planinarenje kroz nacionalni park Tara",
    "difficultyLevel": "MEDIUM",
    "basePrice": 75.0,
    "guideId": 1
  }'
```

#### Filtrirati po maksimalnoj ceni
```bash
curl -X GET "http://localhost:8084/api/adventures/filter/price?maxPrice=100"
```

#### Filtrirati po nivou tezine
```bash
curl -X GET "http://localhost:8084/api/adventures/filter/difficulty?difficulty=EASY"
```

#### Dobaviti dostupne termine
```bash
curl -X GET http://localhost:8084/api/timeslots
```

#### Rezervisati termin (slot ID = 1)
```bash
curl -X POST http://localhost:8084/api/timeslots/1/book
```

### Baza podataka

Baza se automatski inicijalizuje sa test podacima pri svakom pokretanju (`data.sql`):
- 2 kategorije avantura
- 1 avantura (Tara Mountain Trek)
- Zahtevi za opremu
- Dostupni termini
- Recenzije

Pristup H2 konzoli: http://localhost:8084/h2-console

| Polje | Vrednost |
|---|---|
| JDBC URL | `jdbc:h2:mem:adventuresdb` |
| Korisnicko ime | `sa` |
| Lozinka | (prazno) |

### Pokretanje testova

```bash
cd adventures
mvn test
```

DRUGI DEO PROJEKTA

### Tehnološki stek

Database: MySQL/PostgreSQL (migrirano sa H2 in-memory).
Containerization: Docker (Multi-stage build).
Configuration: Centralizovano putem Config Service-a.
Communication: Feign klijenti optimizovani za Docker mrežu.

### Docker specifikacija

Ovaj mikroservis koristi Multi-stage Docker build kako bi se osigurala minimalna potrošnja resursa:
Build Stage: Koristi maven:3.8.5-openjdk-17 za kompajliranje i kreiranje izvršnog .jar fajla.
Runtime Stage: Koristi openjdk:17-jdk-slim (JRE), čime je veličina finalne slike smanjena za ~70% u odnosu na standardne slike.


# Adventures Microservice - System Documentation (Zadatak 2 & Zadatak 3)

Ovaj mikroservis je ključna komponenta sistema za upravljanje turističkim aranžmanima i zadužen je za upravljanje avanturama, kategorijama avantura, recenzijama, vremenskim slotovima i specifičnim zahtevima za opremu.

---

## 🛠️ Tehnološki Stog
* **Java 17 / Spring Boot 3.2.4**
* **Spring Data JPA & MySQL** (Perzistencija podataka)
* **Spring Cloud Config Client** (Centralizovana konfiguracija)
* **Spring Cloud Netflix Eureka Client** (Servisni registar i Service Discovery)
* **Spring Boot Starter AMQP (RabbitMQ)** (Asinhrona komunikacija zasnovana na događajima)
* **Micrometer Tracing + OpenTelemetry (Otel)** (Distribuirano trasiranje po W3C standardu)
* **Loki Logback Appender** (Centralizovano prikupljanje logova)

---

### Zadatak 2: Asinhrona Komunikacija & Perzistencija

### 1. Model Podataka i Relaciona Baza
Servis koristi deljenu MySQL bazu podataka (`travel_db`). Svi entiteti (`Adventure`, `AdventureCategory`, `AdventureReview`, `GearRequirement`, `TimeSlot`) su mapirani korišćenjem JPA anotacija. Strategija ažuriranja baze u razvojnom okruženju je postavljena na `update`.

### 2. Event-Driven Arhitektura (RabbitMQ)
U cilju labavog spregnutog dizajna (loosely coupled), servis komunicira asinhrono sa ostalim komponentama sistema kada dođe do izmena u katalozima.
* **Exchange:** `adventure_exchange` (Tip: `topic`, trajan/durable).
* **Kreiranje avanture:** Kada klijent pošalje `POST` zahtev za kreiranje nove avanture, servis uspešno snima podatke u bazu, vraća brz odgovor `200 OK` klijentu, i asinhrono emituje događaj na exchange sa routing key-em `adventure.created`.
* **Redovi (Queues):** Poruka se prosleđuje u `adventure_created_queue` gde je drugi servisi mogu konzumirati bez blokiranja primarnog korisničkog toka.

---

## Zadatak 3: Visoka Dostupnost & Observabilnost

### 1. Horizontalno Skaliranje i Stateless Dizajn
* **Skaliranje:** Servis je konfigurisan za dinamičko horizontalno skaliranje i pokreće se u **minimum 3 instance** unutar Docker okruženja pomoću namenske PowerShell skripte (`--scale adventures-service=3`).
* **Stateless Arhitektura:** Servis je u potpunosti **bez stanja (stateless)**. Ne koristi HTTP sesije i ne čuva nikakve podatke o stanju aplikacije u lokalnoj memoriji (RAM-u). Svo stanje se delegira MySQL bazi podataka i RabbitMQ brokeru. Ovo omogućava API Gateway Load Balancer-u da potpuno bezbedno raspoređuje dolazne zahteve po **Round-Robin** principu na bilo koju od 3 dostupne instance.
* **Jedinstveni ID Instance:** Kako bi se sprečio konflikt na Eureka serveru, konfigurisan je dinamički identifikator instance preko environment varijable:
  `EUREKA_INSTANCE_INSTANCE_ID=${spring.application.name}:${random.value}`
  Ovo omogućava Eureki da ispravno registruje sve tri instance pod unikatnim nazivima.

### 2. Distribuirano Trasiranje (W3C Format)
Servis integriše `micrometer-tracing-bridge-otel` i `opentelemetry-extension-trace-propagators`.
* **Propagacija:** Kada zahtev prođe kroz API Gateway, automatski se generiše jedinstveni `traceId`. Taj ID se kroz unutrašnju Docker mrežu (`micro-network`) propagira do ovog servisa u standardizovanom **W3C `traceparent`** formatu unutar HTTP zaglavlja.
* **Uniformni Logovi:** Svaki ispis u konzoli prati strogo definisan obrazac:
  `service=adventures-service instance=${HOSTNAME} traceId=%X{traceId} spanId=%X{spanId}`
  Ovo omogućava potpuno praćenje (end-to-end tracing) jednog korisničkog zahteva kroz sve podsisteme.

### 3. Centralizovani Loki Logovi & Grafana
Pored lokalnog ispisa, ugrađen je `Loki4jAppender` unutar `logback-spring.xml` konfiguracije.
* Vršne tekstualne poruke se obogaćuju metapodacima (`app=adventures-service`, `host=${HOSTNAME}`, `level=%level`) i šalju na centralizovani Loki server unutar mreže na adresu `http://loki:3100/loki/api/v1/push`.
* Logovi su vizuelizovani na centralnom Grafana Dashboard-u kroz namenske LogQL panele koji prate performanse i greške u realnom vremenu.