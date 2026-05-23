package main.application.client;

import main.application.client.dto.BookingDTO;
import main.application.client.dto.BookingFinancialSummaryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "bookingClient" , url = "${bookings.service.url}")
public interface BookingClient {

    @GetMapping("/api/bookings/{id}")
    BookingDTO findBookingById(@PathVariable Integer id);

    @GetMapping("/api/bookings/{id}/totalprice")
    Double totalPrice(@PathVariable Integer id);

    @GetMapping("/api/bookings/{id}/financial-summary")
    BookingFinancialSummaryDTO findFinancialSummaryById(@PathVariable Integer id);
}
