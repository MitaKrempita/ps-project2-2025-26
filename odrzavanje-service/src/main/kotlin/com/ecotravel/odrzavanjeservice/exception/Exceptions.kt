package com.ecotravel.odrzavanjeservice.exception

import org.springframework.http.HttpStatus

class ResourceNotFoundException(message: String) : RuntimeException(message)

class BadRequestException(message: String) : RuntimeException(message)

class ValidationException(message: String) : RuntimeException(message)

class SmestajUnavailableException(message: String) : RuntimeException(message)

class BookingServiceUnavailableException(message: String) : RuntimeException(message)

class WorkerOverloadedException(message: String) : RuntimeException(message)

class ForbiddenException(message: String) : RuntimeException(message)

class RemoteServiceException(
    val status: HttpStatus,
    message: String
) : RuntimeException(message)
