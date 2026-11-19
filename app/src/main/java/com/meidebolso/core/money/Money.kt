package com.meidebolso.core.money

data class Money(
    val amountMinor: Long,
    val currencyCode: String = "BRL",
) {
    fun isZero(): Boolean = amountMinor == 0L

    fun formatBrl(): String {
        val reais = amountMinor / 100
        val cents = kotlin.math.abs(amountMinor % 100)
        return "R$ %d,%02d".format(reais, cents)
    }

    operator fun plus(other: Money): Money {
        require(currencyCode == other.currencyCode) { "Currency mismatch" }
        return Money(amountMinor + other.amountMinor, currencyCode)
    }

    operator fun minus(other: Money): Money {
        require(currencyCode == other.currencyCode) { "Currency mismatch" }
        return Money(amountMinor - other.amountMinor, currencyCode)
    }

    companion object {
        val ZERO = Money(0)
        fun fromReais(reais: Long, cents: Long = 0): Money {
            require(cents in 0..99) { "cents must be 0..99" }
            val sign = if (reais < 0) -1 else 1
            return Money(reais * 100 + sign * cents)
        }
    }
}
