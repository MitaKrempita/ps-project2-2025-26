package com.ecotravel.smestajservice.repository

import com.ecotravel.smestajservice.model.AvailabilityCalendar
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.time.LocalDate

interface AvailabilityCalendarRepository : JpaRepository<AvailabilityCalendar, Int> {

    fun findByUnitId(unitId: Int): List<AvailabilityCalendar>

    @Query("SELECT a FROM AvailabilityCalendar a WHERE a.unit.id = :unitId AND a.startDate <= :endDate AND a.endDate >= :startDate")
    fun findOverlapping(unitId: Int, startDate: LocalDate, endDate: LocalDate): List<AvailabilityCalendar>

    @Query("SELECT a FROM AvailabilityCalendar a WHERE a.unit.id = :unitId AND a.reason = :reason")
    fun findByUnitIdAndReason(unitId: Int, reason: String): List<AvailabilityCalendar>
}
