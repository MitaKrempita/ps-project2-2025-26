package com.ecotravel.odrzavanjeservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "work_orders")
class WorkOrder(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name = "unit_id", nullable = false)
    var unitId: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id", nullable = false)
    var worker: Worker? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    var task: MaintenanceTask? = null,

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    var status: WorkOrderStatus = WorkOrderStatus.PENDING,

    @Column(name = "scheduled_for", nullable = false)
    var scheduledFor: LocalDateTime? = null,

    @Column(name = "completion_date")
    var completionDate: LocalDate? = null
)
