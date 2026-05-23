package com.ecotravel.odrzavanjeservice.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.cloud.context.config.annotation.RefreshScope
import org.springframework.stereotype.Component

@Component
@RefreshScope
class AppConfig {

    @Value("\${unit.service.url:http://localhost:8087}")
    var unitServiceUrl: String = "http://localhost:8087"

    @Value("\${booking.service.url:http://localhost:8082}")
    var bookingServiceUrl: String = "http://localhost:8082"

    @Value("\${app.worker.overload.minutes:480}")
    var workerOverloadMinutes: Int = 480
}
