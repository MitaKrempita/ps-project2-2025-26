package com.ecotravel.smestajservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "units")
class Unit (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name="name", nullable = false)
    var name: String? = null,

    @Column(name="unit_type", nullable = false)
    var unitType: String? = null,

    @Column(nullable = false)
    var basePricePerNight: Double? = null,

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id", unique = true, nullable = false)
    var address: Address? = null,

    @ManyToMany
    @JoinTable(
        name = "unit_facilities",
        joinColumns = [JoinColumn(name = "unit_id")],
        inverseJoinColumns = [JoinColumn(name = "facility_id")]
    )
    var facilities: MutableSet<Facility> = mutableSetOf(),

    @OneToMany(mappedBy = "unit")
    var priceTiers: MutableSet<PriceTier> = mutableSetOf()
)