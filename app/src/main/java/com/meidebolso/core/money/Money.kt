package com.meidebolso.core.money
data class Money(val amountMinor:Long,val currencyCode:String="BRL"){fun formatBrl():String{val reais=amountMinor/100; val cents=kotlin.math.abs(amountMinor%100); return "R$ %d,%02d".format(reais,cents)}}
