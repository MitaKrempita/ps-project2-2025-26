package com.ecotravel.odrzavanjeservice.exception

import com.ecotravel.odrzavanjeservice.dto.ErrorResponse
import io.github.resilience4j.circuitbreaker.CallNotPermittedException
import jakarta.servlet.http.HttpServletRequest
import org.slf4j.MDC
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException::class)
    fun handleValidation(ex: ValidationException, req: HttpServletRequest) =
        build(HttpStatus.BAD_REQUEST, ex.message ?: "Podaci nisu validni", req)

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequest(ex: BadRequestException, req: HttpServletRequest) =
        build(HttpStatus.BAD_REQUEST, ex.message ?: "Neispravan zahtev", req)

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleNotFound(ex: ResourceNotFoundException, req: HttpServletRequest) =
        build(HttpStatus.NOT_FOUND, ex.message ?: "Resurs nije pronadjen", req)

    @ExceptionHandler(WorkerOverloadedException::class)
    fun handleWorkerOverloaded(ex: WorkerOverloadedException, req: HttpServletRequest) =
        build(HttpStatus.CONFLICT, ex.message ?: "Radnik je preopterecen", req)

    @ExceptionHandler(ForbiddenException::class)
    fun handleForbidden(ex: ForbiddenException, req: HttpServletRequest) =
        build(HttpStatus.FORBIDDEN, ex.message ?: "Nemate pravo pristupa", req)

    @ExceptionHandler(SmestajUnavailableException::class)
    fun handleSmestajUnavailable(ex: SmestajUnavailableException, req: HttpServletRequest) =
        build(HttpStatus.SERVICE_UNAVAILABLE, ex.message ?: "Smestaj-service nije dostupan", req)

    @ExceptionHandler(BookingServiceUnavailableException::class)
    fun handleBookingUnavailable(ex: BookingServiceUnavailableException, req: HttpServletRequest) =
        build(HttpStatus.SERVICE_UNAVAILABLE, ex.message ?: "Rezervacije-service nije dostupan", req)

    @ExceptionHandler(CallNotPermittedException::class)
    fun handleCircuitOpen(ex: CallNotPermittedException, req: HttpServletRequest) =
        build(
            HttpStatus.SERVICE_UNAVAILABLE,
            "Osigurac je otvoren, udaljeni servis trenutno nije dostupan. Pokusajte ponovo kasnije.",
            req
        )

    @ExceptionHandler(RemoteServiceException::class)
    fun handleRemote(ex: RemoteServiceException, req: HttpServletRequest) =
        build(ex.status, ex.message ?: "Udaljeni servis je vratio gresku", req)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationArgs(ex: MethodArgumentNotValidException, req: HttpServletRequest): ResponseEntity<ErrorResponse> {
        val poruke = ex.bindingResult.fieldErrors.joinToString("; ") { "${it.field}: ${it.defaultMessage}" }
        return build(HttpStatus.BAD_REQUEST, poruke, req)
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneral(ex: Exception, req: HttpServletRequest) =
        build(HttpStatus.INTERNAL_SERVER_ERROR, "Interna greska servera: ${ex.javaClass.simpleName}", req)

    private fun build(status: HttpStatus, message: String, req: HttpServletRequest): ResponseEntity<ErrorResponse> {
        val body = ErrorResponse(
            status = status.value(),
            message = message,
            path = req.requestURI,
            traceId = MDC.get("traceId")
        )
        return ResponseEntity(body, status)
    }
}
