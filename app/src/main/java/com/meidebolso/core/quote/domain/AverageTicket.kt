package com.meidebolso.core.quote.domain

object AverageTicket {
    fun ofAmounts(amountsMinor: List<Long>): Long {
        if (amountsMinor.isEmpty()) return 0L
        return amountsMinor.sum() / amountsMinor.size
    }

    fun ofPaidQuotes(quotes: List<Quote>): Long =
        ofAmounts(quotes.filter { it.status == QuoteStatus.PAID }.map { it.amountMinor })
}
