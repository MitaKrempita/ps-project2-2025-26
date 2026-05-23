package com.ecotravel.smestajservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableFeignClients
class SmestajServiceApplication

fun main(args: Array<String>) {
    runApplication<SmestajServiceApplication>(*args)
}
