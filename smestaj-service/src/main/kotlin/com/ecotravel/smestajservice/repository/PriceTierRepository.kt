package com.ecotravel.smestajservice.repository

import com.ecotravel.smestajservice.model.PriceTier
import org.springframework.data.jpa.repository.JpaRepository

interface PriceTierRepository : JpaRepository<PriceTier, Int> {

    fun findByUnitId(unitId: Int): List<PriceTier>
}
