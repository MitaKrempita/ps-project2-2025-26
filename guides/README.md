# Guides Mikroservis

## Tehnicke specifikacije

| Stavka | Vrednost |
|---|---|
| Java verzija | 22 |
| Spring Boot | 3.2.4 |
| Spring Cloud | 2023.0.0 |
| Baza podataka | H2 (in-memory) |
| Build alat | Maven |
| **Port** | **8086** |

### Kljucne zavisnosti

- `spring-boot-starter-web` — REST API
- `spring-boot-starter-data-jpa` — JPA/Hibernate ORM
- `spring-boot-starter-validation` — validacija ulaznih podataka
- `spring-boot-starter-actuator` — health i monitoring endpointi
- `spring-cloud-starter-config` — podrska za Config Server
- `spring-cloud-starter-openfeign` — meduservisna komunikacija (pozivi ka Adventures servisu)
- `resilience4j-spring-boot3` — circuit breaker, retry, rate limiter
- `springdoc-openapi-starter-webmvc-ui` — Swagger/OpenAPI dokumentacija
- `lombok` — redukcija boilerplate koda
- `h2` — in-memory relaciona baza podataka

---

## Opis poslovne logike

Guides mikroservis upravlja profilima planinarskih i avanturistickih vodica. Servis pokriva sledece domene:

- **Guides** — registracija, azuriranje i pretraga vodica. Vodic ima ime, prezime, biografiju i prosecnu ocenu (0.0–5.0). Servis pruza pretragu po jeziku i filtiranje po minimalnoj oceni.
- **Certifications** — sertifikati koje vodic poseduje (naziv, telo koje ih izdaje, datum isteka). Servis omogucava pracenje sertifikata koji isticu u narednih 30 dana.
- **Languages** — jezici koje vodic govori. Podrska za vise-jezicnu pretragu vodica.

Servis komunicira sa **Adventures mikroservisom** putem Feign klijenta (`http://localhost:8084/api/adventures`) i primenjuje obrasce otpornosti kako bi se gracefully degradirao u slucaju nedostupnosti tog servisa.

### Obrasci otpornosti

| Obrazac | Naziv instance | Konfiguracija |
|---|---|---|
| Circuit Breaker | `adventureService` | Prozor: 10, prag gresaka: 50%, cekanje u otvorenom stanju: 10s, poluotvoreno: 3 poziva |
| Retry | `adventureRetry` | Maks. pokusaji: 3, cekanje: 2s |
| Rate Limiter | `createGuide` | 3 zahteva / 60s |
| Rate Limiter | `updateGuide` | 5 zahteva / 60s |

---

## Implementirani endpointi

### GuidesController — `/api/guides`

| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/api/guides` | Vraca listu svih vodica sa profilima |
| GET | `/api/guides/{id}` | Vraca profil vodica po ID-ju |
| POST | `/api/guides` | Registruje novog vodica (ime, prezime, bio, ocena) |
| PUT | `/api/guides/{id}` | Azurira podatke o vodicu |
| DELETE | `/api/guides/{id}` | Brise vodica po ID-ju |
| GET | `/api/guides/search/language?langCode={code}` | Pronalazi vodice koji govore zadati jezik (npr. `EN`, `SRB`, `DE`) |
| GET | `/api/guides/search/rating?minRating={rating}` | Vraca vodice sa prosecnom ocenom >= zadatoj vrednosti |
| GET | `/api/guides/{id}/stats` | Vraca statistike vodica: broj aktivnih sertifikata, broj jezika, prosecna ocena |
| GET | `/api/guides/{guideId}/adventures` | Vraca sve avanture vodica pozivom Adventures servisa (sa circuit breaker fallback-om) |
| GET | `/api/guides/adventures/cheapest` | Vraca najjeftiniju dostupnu avantuру pozivom Adventures servisa (sa circuit breaker fallback-om) |

### CertificationsController — `/api/certifications`

| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/api/certifications/expired` | Vraca listu sertifikata koji isticu u narednih 30 dana |

### LanguagesController — `/api/languages`

| Metoda | Putanja | Opis |
|---|---|---|
| GET | `/api/languages` | Vraca listu svih dostupnih jezika u sistemu |

---

## Mrezni port

Servis operise na portu **`8086`**.

Konfiguracija se ucitava sa Config Servera pri pokretanju. Relevantna datoteka:
`ConfigService/src/main/resources/config/guides-service.properties`

| Resurs | URL |
|---|---|
| Swagger UI | http://localhost:8086/swagger-ui.html |
| H2 konzola | http://localhost:8086/h2-console |
| Health check | http://localhost:8086/actuator/health |
| Circuit breakers | http://localhost:8086/actuator/circuitbreakers |
| Rate limiters | http://localhost:8086/actuator/ratelimiters |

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

# 2. Pokrenuti Guides servis
cd guides
mvn spring-boot:run
```

Alternativno iz IDE (IntelliJ IDEA / Eclipse):
1. Importovati projekat kao Maven projekat
2. Pokrenuti `Main.java` iz `ConfigService` modula
3. Pokrenuti `Main.java` iz `guides` modula

### Provera uspesnog pokretanja

```bash
curl http://localhost:8086/actuator/health
```

Ocekivani odgovor: `{"status":"UP"}`

### Primeri testiranja endpointa

#### Dobaviti sve vodice
```bash
curl -X GET http://localhost:8086/api/guides
```

#### Registrovati novog vodica
```bash
curl -X POST http://localhost:8086/api/guides \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Marko",
    "lastName": "Markovic",
    "bio": "Iskusni planinski vodic sa 10 godina iskustva.",
    "rating": 4.9
  }'
```

#### Pretraga po jeziku
```bash
curl -X GET "http://localhost:8086/api/guides/search/language?langCode=EN"
```

#### Pretraga po minimalnoj oceni
```bash
curl -X GET "http://localhost:8086/api/guides/search/rating?minRating=4.5"
```

#### Statistike vodica (ID = 1)
```bash
curl -X GET http://localhost:8086/api/guides/1/stats
```

#### Sertifikati koji isticu uskoro
```bash
curl -X GET http://localhost:8086/api/certifications/expired
```

#### Svi jezici u sistemu
```bash
curl -X GET http://localhost:8086/api/languages
```

### Baza podataka

Baza se automatski inicijalizuje sa test podacima pri svakom pokretanju (`data.sql`):
- 3 jezika: engleski (EN), srpski (SRB), nemacki (DE)
- 1 vodic: Marko Markovic (ocena 4.9)
- 1 sertifikat: Rescue Diver — PADI (istice 2028-12-31)

Pristup H2 konzoli: http://localhost:8086/h2-console

| Polje | Vrednost |
|---|---|
| JDBC URL | `jdbc:h2:mem:guidesdb` |
| Korisnicko ime | `sa` |
| Lozinka | (prazno) |

### Pokretanje testova

```bash
cd guides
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

# Guides Microservice - System Documentation (Zadatak 2 & Zadatak 3)

Ovaj mikroservis je zadužen za evidenciju i upravljanje turističkim vodičima, njihovim sertifikatima, licencama i jezicima koje govore. On obezbeđuje kritične informacije o osoblju koje je dodeljeno avanturama.

---

## 🛠️ Tehnološki Stog
* **Java 17 / Spring Boot**
* **Spring Data JPA & MySQL** (Perzistencija podataka)
* **Spring Cloud Config Client** (Centralizovana konfiguracija)
* **Spring Cloud Netflix Eureka Client** (Servisni registar i Service Discovery)
* **Spring Boot Starter AMQP (RabbitMQ)** (Asinhrona komunikacija)
* **Micrometer Tracing + OpenTelemetry (Otel)** (W3C distribuirano trasiranje)
* **Loki Logback Appender** (Centralizovani logovi)

---

## Zadatak 2: Perzistencija i Integracija

### 1. Model Podataka i Relaciona Baza
Servis koristi `travel_db` MySQL bazu podataka. Entiteti unutar ovog servisa su `Guide`, `Certification` i `Language`. Sve tabele se automatski verifikuju i ažuriraju kroz Hibernate DDL auto-configuration opciju postavljenu na `update`.

### 2. Sinkronizacija i Komunikacija
Servis je povezan na zajednički RabbitMQ broker (`rabbitmq-broker`) i spreman je da prima i šalje događaje vezane za status vodiča na sistemu, osiguravajući konzistentnost podataka između kataloga vodiča i servisa za rezervacije (Booking).

---

## Zadatak 3: Skalabilnost & Observabilnost

### 1. Arhitektura Visoke Dostupnosti i Stateless Dizajn
* **Stateless Arhitektura:** Baš kao i ostatak sistema, `guides-service` je dizajniran kao **stateless** komponenta. Sve informacije o sesijama ili stanju vodiča nalaze se u MySQL bazi, što omogućava nesmetano gašenje, podizanje i skaliranje instanci u produkcionom okruženju.
* **Load Balancing:** API Gateway prepoznaje servis preko Eureke i ravnopravno distribuira saobraćaj ka njemu koristeći predefinisani kružni algoritam (Round-Robin), eliminišući mogućnost preopterećenja jedne tačke u sistemu (Single Point of Failure).

### 2. W3C Trasiranje i Distribuirani Kontekst
Servis koristi OpenTelemetry standard za ekstrakciju korelacionih identifikatora iz dolaznih HTTP zahteva.
* Ako zahtev inicijalno potiče sa API Gateway-a, ovaj servis preuzima postojeći `traceId` iz W3C zaglavlja i nastavlja logovanje pod istim identifikatorom.
* Logovi u konzoli su uniformisani i sadrže oznaku `service=guides-service`, trenutni `host` (ID kontejnera), kao i pripadajuće `traceId` i `spanId` vrednosti.

### 3. Centralizovani Loki Logovi & Grafana Dashboard
* Unutar servisa je implementiran `logback-spring.xml` sa namenskim Loki apenderom.
* Svi logovi se u realnom vremenu strimuju ka `http://loki:3100`, gde su označeni labelom `app=guides-service`.
* Kroz Grafana Dashboard vrši se poslovna analitika i nadgledanje stabilnosti rada ovog servisa pod simuliranim opterećenjem korisničkih zahteva, omogućavajući brzu identifikaciju potencijalnih uskih grla u raspodeli vodiča po turama.