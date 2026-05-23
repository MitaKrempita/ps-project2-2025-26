package com.ecotravel.odrzavanjeservice.service

import com.ecotravel.odrzavanjeservice.dto.WorkerDTO
import com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadDTO
import com.ecotravel.odrzavanjeservice.exception.ResourceNotFoundException
import com.ecotravel.odrzavanjeservice.mapper.WorkerMapper
import com.ecotravel.odrzavanjeservice.repository.WorkOrderRepository
import com.ecotravel.odrzavanjeservice.repository.WorkerRepository
import org.springframework.stereotype.Service

@Service
class WorkerService(
    private val workerRepository: WorkerRepository,
    private val workOrderRepository: WorkOrderRepository
) {

    fun getAllWorkers(): List<WorkerDTO> =
        workerRepository.findAll().map { WorkerMapper.toDTO(it) }

    fun getWorkerById(id: Int): WorkerDTO {
        val worker = workerRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radnik sa ID $id ne postoji") }
        return WorkerMapper.toDTO(worker)
    }

    fun getWorkersBySpeciality(speciality: String): List<WorkerDTO> =
        workerRepository.findBySpeciality(speciality).map { WorkerMapper.toDTO(it) }

    fun createWorker(dto: WorkerDTO): WorkerDTO {
        val entity = WorkerMapper.toEntity(dto)
        val saved = workerRepository.save(entity)
        return WorkerMapper.toDTO(saved)
    }

    fun updateWorker(id: Int, dto: WorkerDTO): WorkerDTO {
        val existing = workerRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radnik sa ID $id ne postoji") }

        existing.firstName = dto.firstName
        existing.lastName = dto.lastName
        existing.phone = dto.phone
        existing.speciality = dto.speciality

        val saved = workerRepository.save(existing)
        return WorkerMapper.toDTO(saved)
    }

    fun deleteWorker(id: Int) {
        if (!workerRepository.existsById(id)) {
            throw ResourceNotFoundException("Radnik sa ID $id ne postoji")
        }
        workerRepository.deleteById(id)
    }

    fun getWorkerWorkload(id: Int): WorkerWorkloadDTO {
        val worker = workerRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radnik sa ID $id ne postoji") }

        val activeOrders = workOrderRepository.findByWorkerId(id)
            .filter { it.status != com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED }
        val totalMinutes = workOrderRepository.sumActiveEstimatedDurationByWorker(id)

        return WorkerWorkloadDTO(
            workerId = worker.id!!,
            workerName = "${worker.firstName} ${worker.lastName}",
            speciality = worker.speciality!!,
            activeOrdersCount = activeOrders.size,
            totalEstimatedMinutes = totalMinutes,
            totalEstimatedHours = Math.round(totalMinutes / 60.0 * 100.0) / 100.0
        )
    }
}
