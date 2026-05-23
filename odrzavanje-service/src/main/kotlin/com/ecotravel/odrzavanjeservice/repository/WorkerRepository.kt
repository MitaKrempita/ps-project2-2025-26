package com.ecotravel.odrzavanjeservice.repository

import com.ecotravel.odrzavanjeservice.model.Worker
import org.springframework.data.jpa.repository.JpaRepository

interface WorkerRepository : JpaRepository<Worker, Int> {

    fun findBySpeciality(speciality: String): List<Worker>
}
