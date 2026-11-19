package com.meidebolso.core.service.data
import com.meidebolso.core.service.data.dto.ListServicesResponseDto
interface ServiceDataSource{suspend fun listServices():ListServicesResponseDto}
