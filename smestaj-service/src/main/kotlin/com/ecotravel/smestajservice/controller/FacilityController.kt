package com.ecotravel.smestajservice.controller

import com.ecotravel.smestajservice.dto.FacilityDTO
import com.ecotravel.smestajservice.security.RoleChecker
import com.ecotravel.smestajservice.service.FacilityService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/facilities")
@CrossOrigin(origins = ["http://localhost:8080"])
class FacilityController(
    private val facilityService: FacilityService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getAllFacilities(): ResponseEntity<List<FacilityDTO>> =
        ResponseEntity.ok(facilityService.getAllFacilities())

    @GetMapping("/{id}")
    fun getFacility(@PathVariable id: Int): ResponseEntity<FacilityDTO> =
        ResponseEntity.ok(facilityService.getFacilityById(id))

    @PostMapping
    fun createFacility(
        @Valid @RequestBody dto: FacilityDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<FacilityDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(facilityService.createFacility(dto))
    }

    @PutMapping("/{id}")
    fun updateFacility(
        @PathVariable id: Int,
        @Valid @RequestBody dto: FacilityDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<FacilityDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.ok(facilityService.updateFacility(id, dto))
    }

    @DeleteMapping("/{id}")
    fun deleteFacility(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        facilityService.deleteFacility(id)
        return ResponseEntity.noContent().build()
    }
}
