package com.ecotravel.smestajservice.config

import com.ecotravel.smestajservice.exception.FeignErrorDecoder
import com.ecotravel.smestajservice.interceptor.FeignHeaderInterceptor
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
