package com.meidebolso.feature.provider.summary

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus

data class OpenQuotesSummary(
    val openCount: Int,
    val sentCount: Int,
    val openAmountMinor: Long,
) {
    companion object {
        fun from(quotes: List<Quote>): OpenQuotesSummary {
            val open = quotes.filter { it.status == QuoteStatus.OPEN }
            val sent = quotes.filter { it.status == QuoteStatus.SENT }
            return OpenQuotesSummary(
                openCount = open.size,
                sentCount = sent.size,
                openAmountMinor = open.sumOf { it.amountMinor },
            )
        }
    }
}
