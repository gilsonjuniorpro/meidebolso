package com.meidebolso.core.quote.data.mock

import com.meidebolso.core.quote.data.dto.QuoteDto

object QuoteSeed {
    val quotes = listOf(
        QuoteDto(
            id = "qt_ana_install",
            clientId = "cli_ana",
            clientName = "Ana Paula",
            serviceId = "svc_install",
            serviceName = "Instalação elétrica",
            amountMinor = 18000,
            status = "OPEN",
            notes = "Inclui materiais básicos",
        ),
        QuoteDto(
            id = "qt_ana_visit",
            clientId = "cli_ana",
            clientName = "Ana Paula",
            serviceId = "svc_visit",
            serviceName = "Visita técnica",
            amountMinor = 8000,
            status = "OPEN",
            notes = "",
        ),
        QuoteDto(
            id = "qt_carla_hour",
            clientId = "cli_carla",
            clientName = "Carla Mendes",
            serviceId = "svc_hour",
            serviceName = "Hora técnica",
            amountMinor = 12000,
            status = "OPEN",
            notes = "Estimativa de 2 horas",
        ),
        QuoteDto(
            id = "qt_bruno_paid",
            clientId = "cli_bruno",
            clientName = "Bruno Costa",
            serviceId = "svc_visit",
            serviceName = "Visita técnica",
            amountMinor = 8000,
            status = "PAID",
            notes = "Pago via PIX demo",
        ),
        QuoteDto(
            id = "qt_diego_emergency",
            clientId = "cli_diego",
            clientName = "Diego Souza",
            serviceId = "svc_emergency",
            serviceName = "Atendimento emergencial",
            amountMinor = 25000,
            status = "OPEN",
            notes = "Disponível em horário comercial",
        ),
    )
}
