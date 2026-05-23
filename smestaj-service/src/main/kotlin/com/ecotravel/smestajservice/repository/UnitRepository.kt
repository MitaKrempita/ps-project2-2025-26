package com.ecotravel.smestajservice.repository

import com.ecotravel.smestajservice.model.Unit
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface UnitRepository : JpaRepository<Unit, Int> {

    @Query("SELECT u FROM Unit u JOIN u.address a WHERE " +
            "(:city IS NULL OR a.city = :city) AND " +
            "(:unitType IS NULL OR u.unitType = :unitType) AND " +
            "(:maxPrice IS NULL OR u.basePricePerNight <= :maxPrice)")
    fun findFiltered(city: String?, unitType: String?, maxPrice: Double?): List<Unit>
}
