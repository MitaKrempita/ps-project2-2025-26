package com.ecotravel.odrzavanjeservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "workers")
class Worker(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name = "first_name", nullable = false)
    var firstName: String? = null,

    @Column(name = "last_name", nullable = false)
    var lastName: String? = null,

    @Column(name = "phone", nullable = false)
    var phone: String? = null,

    @Column(name = "speciality", nullable = false)
    var speciality: String? = null,

    @OneToMany(mappedBy = "worker")
    var workOrders: MutableSet<WorkOrder> = mutableSetOf()
)
