BOOKING mikroservis

arhitektura koriscena u mikroservisu:
-api: za specifiranje DTO-eva(request,response,mapper), kao i za enpointe
-application: bavi se service logikom, usecase-ovima primarno
-domain: je biznis logika bez ikakvih zavisnosti za trenutno implementiram sistem
,sadrzi sam model i njegov repository
-interfaces: za mapiranje biznis logike u funkcionalnu, nalaze se entiteti, repozitorijumi mapperi

projekat slusa na portu 8080 localhost (127.x.x.x)
swagger url :http://localhost:8080/swagger-ui/index.html
h2 url: http://localhost:8080/h2-console
datasource url: jdbc:h2:mem:traveldb
username: 6
lozinka: 7

Za lokalno pokretanje projekta potrebna Java
,zavisnosti koje Maven po potrebi instalira

Docker:
    - slika se gradi multi-stage Dockerfile-om
    - build faza koristi JDK i Maven wrapper
    - runtime faza koristi samo JRE i ne-root korisnika
    - konfiguracija baze dolazi iz ConfigService-a preko environment promenljivih
    - u Docker Compose okruzenju servis koristi MySQL bazu `bookingsdb`
    - servis nije direktno izlozen na host, pristup ide preko Gateway-a na portu 8083

ENDPOINTI:
    Booking("/bookings"):
        -getAllBookings:vraca sve bookinge u relaciji
        -getBookingById: vraca konkretan booking po id-u iz relacije
        -getBookingByGuestId: vraca sve bookinge za jednog guest-a po id-u njegovom
        -createBooking: kreira booking 
        -updateBooking: osvezava booking podacima po id-u bookinga
        deleteBooking: brise booking
    BookingStatusLog("/log"):
        -getAllBookingStatusLogs: vraca sve booking status logove
        -getBookingStatusLogById: vraca booking status log po id-u
        -saveBookingStatusLog: kreira booking status log
        -updateBookingStatusLog: menja booking status log po id-u
    CancellationPolicy("/policy"):
        -save: kreira novu otkaznu polisu
        -update: osvezava podacima policy po njenom id-u
        -delete: brise otkaznu polisu
        findById: nalazi otkaznu polisu po id-u
    AddOnItem("/items"):
        -findAll: pronalazi sve dodatak iteme iz realice
        -save: pravi novi dodatak item
        -findById: pronalazi dodatak item po id-u
        -getTotal: vraca ukupnu cenu dodataka po booking id-u
    Guest("/guests"):
        -getAllGuests: vraca sve guestove 
        -getGuestsById: vraca guest-a po id-u
        -getGuestsByEmail: vraca guest-a po email-u
        getGuestsByTelefon: vraca guest-a po telefonu
        saveGuests: cuva guest-a
        deleteGuestsById: brise guest-a
