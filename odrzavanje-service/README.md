# odrzavanje-service

Drugi mikroservis iz prvog dela projekta - prati odrzavanje smestajnih objekata.

Spring Boot 3.4 / Kotlin, H2, JPA. Port 8088.

## Sta je unutra

- Worker - radnik sa specijalnoscu (elektricar, higijenicar, vodoinstalater...)
- MaintenanceTask - tip zadatka sa procenjenim trajanjem u minutima
- WorkOrder - radni nalog (unit + worker + task), status ide PENDING -> IN_PROGRESS -> COMPLETED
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

Swagger: http://localhost:8082/swagger-ui.html
H2 konzola na `/h2-console` (jdbc `jdbc:h2:mem:odrzavanjedb`, user/1234).
