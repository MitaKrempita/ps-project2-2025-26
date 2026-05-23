package com.ecotravel.smestajservice.mapper

import com.ecotravel.smestajservice.dto.AddressDTO
import com.ecotravel.smestajservice.model.Address

object AddressMapper {

    fun toDTO(address: Address) = AddressDTO(
        id = address.id,
        city = address.city!!,
        zipCode = address.zipCode!!,
        streetAddress = address.streetAddress!!
    )

    fun toEntity(dto: AddressDTO) = Address(
        id = dto.id,
        city = dto.city,
        zipCode = dto.zipCode,
        streetAddress = dto.streetAddress
    )
}
