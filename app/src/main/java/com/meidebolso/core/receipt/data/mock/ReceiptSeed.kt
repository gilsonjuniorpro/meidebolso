package com.meidebolso.core.receipt.data.mock

import com.meidebolso.core.receipt.data.dto.ReceiptDto

object ReceiptSeed {
    val receipts = listOf(
        ReceiptDto(
            id = "rcpt_bruno_paid",
            quoteId = "qt_bruno_paid",
            clientName = "Bruno Costa",
            serviceName = "Visita técnica",
            amountMinor = 8000,
            paidAtEpochMs = 1_700_000_000_000L,
        ),
    )
}
