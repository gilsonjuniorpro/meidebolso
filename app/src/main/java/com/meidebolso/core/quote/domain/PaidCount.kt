package com.meidebolso.core.quote.domain

object PaidCount {
    fun of(quotes: List<Quote>): Int =
        quotes.count { it.status == QuoteStatus.PAID }
}
