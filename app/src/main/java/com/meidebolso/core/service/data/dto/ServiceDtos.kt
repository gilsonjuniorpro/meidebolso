package com.meidebolso.core.service.data.dto
data class ListServicesResponseDto(val services:List<ServiceDto>)
data class ServiceDto(val id:String,val name:String,val priceMinor:Long,val unitLabel:String)
