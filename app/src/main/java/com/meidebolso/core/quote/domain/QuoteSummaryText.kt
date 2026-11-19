package com.meidebolso.core.quote.domain

import com.meidebolso.core.money.Money

object QuoteSummaryText {
    fun format(quote: Quote): String {
        val amount = Money(quote.amountMinor).formatBrl()
        return "${quote.clientName} — ${quote.serviceName}: $amount (${quote.status.name.lowercase()})"
    }
}
