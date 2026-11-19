package com.meidebolso.core.service.domain
interface ServiceRepository{suspend fun listServices():Result<List<ServiceItem>>}
