package com.ecotravel.smestajservice.controller

import com.ecotravel.smestajservice.dto.PriceTierCreateDTO
import com.ecotravel.smestajservice.dto.PriceTierResponseDTO
import com.ecotravel.smestajservice.security.RoleChecker
import com.ecotravel.smestajservice.service.PriceTierService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/units/{unitId}/price-tiers")
@CrossOrigin(origins = ["http://localhost:8080"])
class PriceTierController(
    private val priceTierService: PriceTierService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getTiersByUnit(@PathVariable unitId: Int): ResponseEntity<List<PriceTierResponseDTO>> =
        ResponseEntity.ok(priceTierService.getTiersByUnit(unitId))

    @PostMapping
    fun createTier(
        @PathVariable unitId: Int,
        @Valid @RequestBody dto: PriceTierCreateDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<PriceTierResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(priceTierService.createTier(unitId, dto))
    }

    @DeleteMapping("/{id}")
    fun deleteTier(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        priceTierService.deleteTier(id)
        return ResponseEntity.noContent().build()
    }
}
