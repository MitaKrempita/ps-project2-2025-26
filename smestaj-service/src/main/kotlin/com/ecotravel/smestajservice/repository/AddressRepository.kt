package com.ecotravel.smestajservice.repository

import com.ecotravel.smestajservice.model.Address
import org.springframework.data.jpa.repository.JpaRepository

interface AddressRepository : JpaRepository<Address, Int>