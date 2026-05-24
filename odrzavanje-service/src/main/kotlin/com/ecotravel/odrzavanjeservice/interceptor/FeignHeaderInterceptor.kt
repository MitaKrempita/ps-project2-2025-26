package com.ecotravel.odrzavanjeservice.interceptor

import feign.RequestInterceptor
import feign.RequestTemplate
import org.slf4j.MDC
import org.springframework.web.context.request.RequestContextHolder
import org.springframework.web.context.request.ServletRequestAttributes

class FeignHeaderInterceptor : RequestInterceptor {

    override fun apply(template: RequestTemplate) {
        val attrs = RequestContextHolder.getRequestAttributes() as? ServletRequestAttributes
        val request = attrs?.request

        request?.getHeader("X-API-KEY")?.let { template.header("X-API-KEY", it) }
        request?.getHeader("X-User-Roles")?.let { template.header("X-User-Roles", it) }
        request?.getHeader("X-Username")?.let { template.header("X-Username", it) }
        request?.getHeader("X-Authenticated-User")?.let { template.header("X-Authenticated-User", it) }

        val traceId = request?.getHeader("X-B3-TraceId")
            ?: request?.getHeader("X-Trace-ID")
            ?: MDC.get("traceId")
        if (!traceId.isNullOrBlank()) {
            template.header("X-B3-TraceId", traceId)
            template.header("X-Trace-ID", traceId)
        }
    }
}
