package com.ecotravel.odrzavanjeservice.exception

import feign.Response
import feign.codec.ErrorDecoder
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus

class FeignErrorDecoder : ErrorDecoder {

    private val log = LoggerFactory.getLogger(FeignErrorDecoder::class.java)
    private val default = ErrorDecoder.Default()

    override fun decode(methodKey: String, response: Response): Exception {
        val status = HttpStatus.resolve(response.status()) ?: HttpStatus.INTERNAL_SERVER_ERROR
        val body = runCatching {
            response.body()?.asInputStream()?.bufferedReader()?.use { it.readText() } ?: ""
        }.getOrDefault("")

        log.warn("Feign poziv {} vratio status {} sa telom: {}", methodKey, status.value(), body.take(300))

        return when {
            status.is4xxClientError -> RemoteServiceException(status, "Poziv $methodKey odbijen: $body")
            status.is5xxServerError -> RemoteServiceException(status, "Udaljeni servis na $methodKey je vratio gresku: $body")
            else -> default.decode(methodKey, response)
        }
    }
}
