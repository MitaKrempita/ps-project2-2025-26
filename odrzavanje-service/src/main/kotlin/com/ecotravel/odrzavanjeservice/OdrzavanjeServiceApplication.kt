package com.ecotravel.odrzavanjeservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableFeignClients
class OdrzavanjeServiceApplication

fun main(args: Array<String>) {
    runApplication<OdrzavanjeServiceApplication>(*args)
}
