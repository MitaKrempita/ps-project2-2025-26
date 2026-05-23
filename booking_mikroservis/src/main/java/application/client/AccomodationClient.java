package application.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@FeignClient(name = "accomodation-service", url = "${accomodation.service.url:http://localhost:8081}")
public interface AccomodationClient {

    @GetMapping("/units/{id}/availability")
    Boolean checkAvailability(
            @PathVariable("id") Long id,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate);

    @GetMapping("/units/{id}")
    Object getUnitById(@PathVariable("id") Long id);
}
