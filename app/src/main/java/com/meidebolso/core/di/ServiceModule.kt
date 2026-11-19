package com.meidebolso.core.di
import com.meidebolso.core.service.data.*
import com.meidebolso.core.service.data.mock.MockServiceApi
import com.meidebolso.core.service.domain.ServiceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module @InstallIn(SingletonComponent::class) abstract class ServiceBindingsModule{@Binds @Singleton abstract fun bindDs(impl:MockServiceApi):ServiceDataSource; @Binds @Singleton abstract fun bindRepo(impl:ServiceRepositoryImpl):ServiceRepository}
