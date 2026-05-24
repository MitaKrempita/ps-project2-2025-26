package com.ecotravel.odrzavanjeservice.security

import com.ecotravel.odrzavanjeservice.exception.ForbiddenException
import jakarta.servlet.http.HttpServletRequest
import org.springframework.stereotype.Component

@Component
class RoleChecker {

    fun requireAnyRole(request: HttpServletRequest, vararg allowed: String) {
        val header = request.getHeader("X-User-Roles")
        if (header.isNullOrBlank()) {
            throw ForbiddenException("Zaglavlje X-User-Roles je obavezno za ovu operaciju")
        }

        val uloge = header.split(",").map { it.trim().uppercase() }.toSet()
        if (allowed.none { it.uppercase() in uloge }) {
            throw ForbiddenException(
                "Nemate odgovarajucu ulogu. Potrebno: ${allowed.joinToString(" ili ")}, vase: $uloge"
            )
        }
    }
}
