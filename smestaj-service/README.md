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

Adminer (DB admin) dostupan na `http://localhost:8090` - server: `postgres-smestaj`, baza: `smestajdb`.
