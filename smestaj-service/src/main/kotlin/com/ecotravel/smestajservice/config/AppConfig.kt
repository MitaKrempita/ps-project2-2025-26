package com.ecotravel.smestajservice.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.cloud.context.config.annotation.RefreshScope
import org.springframework.stereotype.Component

@Component
@RefreshScope
class AppConfig {

    @Value("\${booking.service.url:http://localhost:8082}")
    var bookingServiceUrl: String = "http://localhost:8082"

    @Value("\${app.booking.lookup.days-ahead:365}")
    var bookingLookupDaysAhead: Long = 365
}
