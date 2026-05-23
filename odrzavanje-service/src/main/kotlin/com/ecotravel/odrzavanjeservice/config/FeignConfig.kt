package com.ecotravel.odrzavanjeservice.config

import com.ecotravel.odrzavanjeservice.exception.FeignErrorDecoder
import com.ecotravel.odrzavanjeservice.interceptor.FeignHeaderInterceptor
import feign.Logger
import feign.RequestInterceptor
import feign.codec.ErrorDecoder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class FeignConfig {

    @Bean
    fun feignHeaderInterceptor(): RequestInterceptor = FeignHeaderInterceptor()

    @Bean
    fun feignErrorDecoder(): ErrorDecoder = FeignErrorDecoder()

    @Bean
    fun feignLoggerLevel(): Logger.Level = Logger.Level.BASIC
}
