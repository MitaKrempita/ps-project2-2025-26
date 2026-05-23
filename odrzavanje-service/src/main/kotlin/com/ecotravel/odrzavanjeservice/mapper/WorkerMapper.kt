package com.ecotravel.odrzavanjeservice.mapper

import com.ecotravel.odrzavanjeservice.dto.WorkerDTO
import com.ecotravel.odrzavanjeservice.model.Worker

object WorkerMapper {

    fun toDTO(worker: Worker) = WorkerDTO(
        id = worker.id,
        firstName = worker.firstName!!,
        lastName = worker.lastName!!,
        phone = worker.phone!!,
        speciality = worker.speciality!!
    )

    fun toEntity(dto: WorkerDTO) = Worker(
        id = dto.id,
        firstName = dto.firstName,
        lastName = dto.lastName,
        phone = dto.phone,
        speciality = dto.speciality
    )
}
