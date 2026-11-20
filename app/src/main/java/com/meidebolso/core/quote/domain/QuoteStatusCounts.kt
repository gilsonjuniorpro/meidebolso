package com.meidebolso.core.quote.domain

data class QuoteStatusCounts(
    val open: Int,
    val sent: Int,
    val approved: Int,
    val rejected: Int,
    val paid: Int,
) {
    val total: Int get() = open + sent + approved + rejected + paid

    companion object {
        fun from(quotes: List<Quote>): QuoteStatusCounts {
            var open = 0
            var sent = 0
            var approved = 0
            var rejected = 0
            var paid = 0
            quotes.forEach { quote ->
                when (quote.status) {
                    QuoteStatus.OPEN -> open++
                    QuoteStatus.SENT -> sent++
                    QuoteStatus.APPROVED -> approved++
                    QuoteStatus.REJECTED -> rejected++
                    QuoteStatus.PAID -> paid++
                }
            }
            return QuoteStatusCounts(open, sent, approved, rejected, paid)
        }
    }
}
