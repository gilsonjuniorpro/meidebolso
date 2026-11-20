package com.meidebolso.core.quote.domain

object RejectedCount {
    fun of(quotes: List<Quote>): Int =
        quotes.count { it.status == QuoteStatus.REJECTED }
}
