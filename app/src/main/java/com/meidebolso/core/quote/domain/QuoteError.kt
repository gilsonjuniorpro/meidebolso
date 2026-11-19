package com.meidebolso.core.quote.domain

sealed class QuoteError : Exception() {
    class Unavailable(
        override val message: String = "Quote catalog unavailable",
    ) : QuoteError()
}
