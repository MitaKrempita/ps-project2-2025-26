package com.ecotravel.smestajservice.controller

import com.ecotravel.smestajservice.dto.PriceCalculationDTO
import com.ecotravel.smestajservice.dto.UnitCreateDTO
import com.ecotravel.smestajservice.dto.UnitResponseDTO
import com.ecotravel.smestajservice.security.RoleChecker
import com.ecotravel.smestajservice.service.UnitService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

@RestController
@RequestMapping("/api/units")
@CrossOrigin(origins = ["http://localhost:8080"])
class UnitController(
    private val unitService: UnitService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getAllUnits(): ResponseEntity<List<UnitResponseDTO>> =
        ResponseEntity.ok(unitService.getAllUnits())

    @GetMapping("/search")
    fun searchUnits(
        @RequestParam(required = false) city: String?,
        @RequestParam(required = false) unitType: String?,
        @RequestParam(required = false) maxPrice: Double?
    ): ResponseEntity<List<UnitResponseDTO>> =
        ResponseEntity.ok(unitService.searchUnits(city, unitType, maxPrice))

    @GetMapping("/{id}")
    fun getUnit(@PathVariable id: Int): ResponseEntity<UnitResponseDTO> =
        ResponseEntity.ok(unitService.getUnitById(id))

    @GetMapping("/{id}/calculate-price")
    fun calculatePrice(
        @PathVariable id: Int,
        @RequestParam checkIn: LocalDate,
        @RequestParam checkOut: LocalDate
    ): ResponseEntity<PriceCalculationDTO> =
        ResponseEntity.ok(unitService.calculatePrice(id, checkIn, checkOut))

    @PostMapping
    fun createUnit(
        @Valid @RequestBody dto: UnitCreateDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<UnitResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(unitService.createUnit(dto))
    }

    @PutMapping("/{id}")
    fun updateUnit(
        @PathVariable id: Int,
        @Valid @RequestBody dto: UnitCreateDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<UnitResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.ok(unitService.updateUnit(id, dto))
    }

    @DeleteMapping("/{id}")
    fun deleteUnit(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        unitService.deleteUnit(id)
        return ResponseEntity.noContent().build()
    }
}
