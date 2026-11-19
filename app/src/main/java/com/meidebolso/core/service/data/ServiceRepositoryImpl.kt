package com.meidebolso.core.service.data
import com.meidebolso.core.service.domain.*
import javax.inject.Inject
import javax.inject.Singleton
@Singleton class ServiceRepositoryImpl @Inject constructor(private val dataSource:ServiceDataSource):ServiceRepository{override suspend fun listServices()=runCatching{dataSource.listServices().services.map{ServiceItem(it.id,it.name,it.priceMinor,it.unitLabel)}}.recoverCatching{throw ServiceError.Unavailable(it.message?:"Service catalog unavailable")}}
