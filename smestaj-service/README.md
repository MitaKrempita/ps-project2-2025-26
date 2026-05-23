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

Swagger: http://localhost:8081/swagger-ui.html
H2: http://localhost:8081/h2-console (jdbc url `jdbc:h2:mem:smestajdb`, user/1234)
