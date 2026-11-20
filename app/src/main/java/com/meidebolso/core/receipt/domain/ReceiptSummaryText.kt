package com.meidebolso.core.receipt.domain

import com.meidebolso.core.money.Money

object ReceiptSummaryText {
    fun format(receipt: Receipt): String {
        val amount = Money(receipt.amountMinor).formatBrl()
        return "Recibo ${receipt.id}: ${receipt.clientName} — ${receipt.serviceName}: $amount"
    }
}
