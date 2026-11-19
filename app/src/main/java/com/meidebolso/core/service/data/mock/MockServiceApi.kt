package com.meidebolso.core.service.data.mock
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.service.data.ServiceDataSource
import com.meidebolso.core.service.data.dto.ListServicesResponseDto
import javax.inject.Inject
import javax.inject.Singleton
@Singleton class MockServiceApi @Inject constructor(private val networkSimulator:DemoNetworkSimulator):ServiceDataSource{override suspend fun listServices()=networkSimulator.run{ListServicesResponseDto(ServiceSeed.services)}}
