package com.meidebolso.core.service.fakes

import com.meidebolso.core.service.domain.ServiceItem
import com.meidebolso.core.service.domain.ServiceRepository

class FakeServiceRepository(
    private val listResult: Result<List<ServiceItem>> = Result.success(emptyList()),
) : ServiceRepository {
    override suspend fun listServices(): Result<List<ServiceItem>> = listResult
}
