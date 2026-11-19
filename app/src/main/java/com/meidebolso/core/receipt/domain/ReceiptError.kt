package com.meidebolso.core.receipt.domain

sealed class ReceiptError : Exception() {
    class Unavailable(
        override val message: String = "Receipt catalog unavailable",
    ) : ReceiptError()
}
