package com.ecotravel.smestajservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany
import jakarta.persistence.Table

@Entity
@Table(name = "facilities")
class Facility (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name = "name", nullable = false)
    var name: String? = null,

    @Column(name = "extra_cost", nullable = false)
    var extraCost : Double? = null,

    @ManyToMany(mappedBy = "facilities")
    var units: MutableSet<Unit> = mutableSetOf()
)