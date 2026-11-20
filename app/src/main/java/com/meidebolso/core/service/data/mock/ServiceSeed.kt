package com.meidebolso.core.service.data.mock

import com.meidebolso.core.service.data.dto.ServiceDto

object ServiceSeed {
    val services = listOf(
        ServiceDto("svc_install", "Instalação elétrica", 18000, "serviço"),
        ServiceDto("svc_visit", "Visita técnica", 8000, "visita"),
        ServiceDto("svc_hour", "Hora técnica", 12000, "hora"),
        ServiceDto("svc_emergency", "Atendimento emergencial", 25000, "serviço"),
    )
}
