package com.ecotravel.smestajservice.repository

import com.ecotravel.smestajservice.model.Facility
import org.springframework.data.jpa.repository.JpaRepository

interface FacilityRepository : JpaRepository<Facility, Int>