FINANCE mikroservis

arhitektura koriscena u mikroservisu:
-api: za specifiranje DTO-eva(request,response,mapper), kao i za enpointe
-application: bavi se service logikom, usecase-ovima primarno
-domain: je biznis logika bez ikakvih zavisnosti za trenutno implementiram sistem
    ,sadrzi sam model i njegov repository
-interfaces: za mapiranje biznis logike u funkcionalnu, nalaze se entiteti, repozitorijumi mapperi

projekat slusa na portu 8081 localhost (127.x.x.x)
swagger url : http://localhost:8081/swagger-ui/index.html
h2 url: http://localhost:8081/h2-console
actuator : http://localhost:8081/actuator
datasource url: jdbc:h2:mem:financedb
username: 6
lozinka: 9

Za lokalno pokretanje projekta potrebna Java
,zavisnosti koje Maven po potrebi instalira

Docker:
    - slika se gradi multi-stage Dockerfile-om
    - build faza koristi JDK i Maven wrapper
    - runtime faza koristi samo JRE i ne-root korisnika
    - konfiguracija baze dolazi iz ConfigService-a preko environment promenljivih
    - u Docker Compose okruzenju servis koristi MySQL bazu `financesdb`
    - servis nije direktno izlozen na host, pristup ide preko Gateway-a na portu 8083

ENDPOINTI:
    Invoice("/invoice"):
        -all():vraca nam sve torke u relaciji
        -findById:vraca torku konkretnu za taj id
        -save:kreira novu torku sa datim RequestDTO-om
        -update:za dati id menja tu torku novim podacima 
        -delete:za trazeni id brise tu torku iz baze
    PaymentMethod("/payment"):
        -findAll():vraca nam sve torke u relaciji
        -findById:vraca torku konkretnu za taj id
        -create:kreira novu torku sa datim RequestDTO-om
        -update:za dati id menja tu torku novim podacima
        -delete:za trazeni id brise tu torku iz baze
    TaxRate("/tax"):
        -findAll():vraca nam sve torke u relaciji
        -findById:vraca torku konkretnu za taj id
        -create:kreira novu torku sa datim RequestDTO-om
        -update:za dati id menja tu torku novim podacima
        -delete:za trazeni id brise tu torku iz baze
    Transaction("/transaction"):
        -findAll():vraca nam sve torke u relaciji
        -findById:vraca torku konkretnu za taj id
        -save:kreira novu torku sa datim RequestDTO-om
        -update:za dati id menja tu torku novim podacima
        -delete:za trazeni id brise tu torku iz baze
