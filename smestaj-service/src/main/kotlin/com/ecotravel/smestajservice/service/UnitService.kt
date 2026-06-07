package com.ecotravel.smestajservice.service

import com.ecotravel.smestajservice.client.BookingFacade
import com.ecotravel.smestajservice.config.AppConfig
import com.ecotravel.smestajservice.dto.PriceCalculationDTO
import com.ecotravel.smestajservice.dto.UnitCreateDTO
import com.ecotravel.smestajservice.dto.UnitResponseDTO
import com.ecotravel.smestajservice.exception.BadRequestException
import com.ecotravel.smestajservice.exception.BookingServiceUnavailableException
import com.ecotravel.smestajservice.exception.ResourceNotFoundException
import com.ecotravel.smestajservice.exception.UnitHasActiveBookingsException
import com.ecotravel.smestajservice.mapper.AddressMapper
import com.ecotravel.smestajservice.mapper.UnitMapper
import com.ecotravel.smestajservice.messaging.UnitCreatedEvent
import com.ecotravel.smestajservice.messaging.UnitDeletedEvent
import com.ecotravel.smestajservice.messaging.UnitEventPublisher
import com.ecotravel.smestajservice.repository.AddressRepository
import com.ecotravel.smestajservice.repository.AvailabilityCalendarRepository
import com.ecotravel.smestajservice.repository.FacilityRepository
import com.ecotravel.smestajservice.repository.UnitRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.temporal.ChronoUnit

@Service
@Transactional
class UnitService(
    private val unitRepository: UnitRepository,
    private val addressRepository: AddressRepository,
    private val facilityRepository: FacilityRepository,
    private val availabilityRepository: AvailabilityCalendarRepository,
    private val bookingFacade: BookingFacade,
    private val appConfig: AppConfig,
    private val unitEventPublisher: UnitEventPublisher
) {

    private val log = LoggerFactory.getLogger(UnitService::class.java)

    fun getAllUnits(): List<UnitResponseDTO> =
        unitRepository.findAll().map { UnitMapper.toResponseDTO(it) }

    fun getUnitById(id: Int): UnitResponseDTO {
        val unit = unitRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $id ne postoji") }
        return UnitMapper.toResponseDTO(unit)
    }

    fun createUnit(dto: UnitCreateDTO): UnitResponseDTO {
        val address = addressRepository.save(AddressMapper.toEntity(dto.address))

        val facilities = if (dto.facilityIds.isNotEmpty()) {
            facilityRepository.findAllById(dto.facilityIds).toMutableSet()
        } else {
            mutableSetOf()
        }

        val unit = UnitMapper.toEntity(dto, facilities)
        unit.address = address

        val saved = unitRepository.save(unit)
        unitEventPublisher.unitCreated(UnitCreatedEvent(
            unitId = saved.id!!,
            name = saved.name!!,
            unitType = saved.unitType ?: "",
            city = saved.address?.city ?: ""
        ))
        return UnitMapper.toResponseDTO(saved)
    }

    fun updateUnit(id: Int, dto: UnitCreateDTO): UnitResponseDTO {
        val existing = unitRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $id ne postoji") }

        existing.address?.let {
            it.city = dto.address.city
            it.zipCode = dto.address.zipCode
            it.streetAddress = dto.address.streetAddress
            addressRepository.save(it)
        }

        existing.name = dto.name
        existing.unitType = dto.unitType
        existing.basePricePerNight = dto.basePricePerNight

        if (dto.facilityIds.isNotEmpty()) {
            existing.facilities = facilityRepository.findAllById(dto.facilityIds).toMutableSet()
        } else {
            existing.facilities.clear()
        }

        val saved = unitRepository.save(existing)
        return UnitMapper.toResponseDTO(saved)
    }

    fun deleteUnit(id: Int) {
        val unit = unitRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $id ne postoji") }

        val danas = LocalDate.now()
        val lookup = bookingFacade.findForUnit(id, danas, danas.plusDays(appConfig.bookingLookupDaysAhead))

        if (lookup.degraded) {
            log.warn("Brisanje jedinice {} odbijeno jer booking servis nije dostupan", id)
            throw BookingServiceUnavailableException(
                "Rezervacije-service trenutno nije dostupan, brisanje jedinice $id nije moguce potvrditi"
            )
        }

        val aktivne = lookup.bookings.filter { it.status?.uppercase() != "CANCELLED" }
        if (aktivne.isNotEmpty()) {
            throw UnitHasActiveBookingsException(
                "Jedinica $id ima ${aktivne.size} aktivnih rezervacija i ne moze biti obrisana"
            )
        }

        unitRepository.deleteById(id)
        unitEventPublisher.unitDeleted(UnitDeletedEvent(unitId = id, name = unit.name ?: ""))
    }

    fun searchUnits(city: String?, unitType: String?, maxPrice: Double?): List<UnitResponseDTO> =
        unitRepository.findFiltered(city, unitType, maxPrice)
            .map { UnitMapper.toResponseDTO(it) }

    fun calculatePrice(unitId: Int, checkIn: LocalDate, checkOut: LocalDate): PriceCalculationDTO {
        val unit = unitRepository.findById(unitId)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $unitId ne postoji") }

        if (!checkOut.isAfter(checkIn)) {
            throw BadRequestException("Datum odlaska mora biti posle datuma dolaska")
        }

        val conflicts = availabilityRepository.findOverlapping(unitId, checkIn, checkOut)
        if (conflicts.isNotEmpty()) {
            throw BadRequestException("Jedinica nije dostupna u periodu $checkIn - $checkOut")
        }

        val nights = ChronoUnit.DAYS.between(checkIn, checkOut)
        val basePrice = unit.basePricePerNight!!

        var totalMultiplier = 0.0
        var currentDate = checkIn
        while (currentDate.isBefore(checkOut)) {
            val tierForDay = unit.priceTiers.find { tier ->
                !currentDate.isBefore(tier.startDate) && !currentDate.isAfter(tier.endDate)
            }
            totalMultiplier += tierForDay?.multiplier ?: 1.0
            currentDate = currentDate.plusDays(1)
        }
        val averageMultiplier = totalMultiplier / nights

        val facilitiesExtra = unit.facilities.sumOf { it.extraCost ?: 0.0 }

        val totalPrice = nights * (basePrice * averageMultiplier + facilitiesExtra)

        return PriceCalculationDTO(
            unitName = unit.name!!,
            checkIn = checkIn,
            checkOut = checkOut,
            nights = nights,
            basePricePerNight = basePrice,
            averageMultiplier = Math.round(averageMultiplier * 100.0) / 100.0,
            facilitiesExtraCost = facilitiesExtra,
            totalPrice = Math.round(totalPrice * 100.0) / 100.0
        )
    }
}
