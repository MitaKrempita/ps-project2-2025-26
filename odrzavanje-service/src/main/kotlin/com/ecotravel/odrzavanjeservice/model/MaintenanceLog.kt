package com.ecotravel.odrzavanjeservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "maintenance_logs")
class MaintenanceLog(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name = "unit_id", nullable = false)
    var unitId: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "work_order_id", nullable = false)
    var workOrder: WorkOrder? = null,

    @Column(name = "description", nullable = false)
    var description: String? = null,

    @Column(name = "completed_at", nullable = false)
    var completedAt: LocalDateTime? = null
)
