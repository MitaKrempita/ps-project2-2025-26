package com.ecotravel.smestajservice.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "addresses")
class Address (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    var id: Int? = null,

    @Column(name = "city", nullable = false)
    var city: String? = null,

    @Column(name = "zip_code", nullable = false)
    var zipCode: String? = null,

    @Column(name="street_address", nullable = false)
    var streetAddress: String? = null

)