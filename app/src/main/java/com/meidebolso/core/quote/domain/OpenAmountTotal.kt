package com.meidebolso.core.quote.domain

object OpenAmountTotal {
    fun of(quotes: List<Quote>): Long =
        quotes.filter { it.status == QuoteStatus.OPEN || it.status == QuoteStatus.SENT }
            .sumOf { it.amountMinor }
}
