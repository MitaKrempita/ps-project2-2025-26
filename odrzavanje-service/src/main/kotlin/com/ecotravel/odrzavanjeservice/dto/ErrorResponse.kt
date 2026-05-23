package com.ecotravel.odrzavanjeservice.dto

import java.time.LocalDateTime

data class ErrorResponse(
    val status: Int,
    val message: String,
    val path: String? = null,
    val traceId: String? = null,
    val timestamp: LocalDateTime = LocalDateTime.now()
)
