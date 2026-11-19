package com.meidebolso.core.di
import com.meidebolso.core.client.data.ClientDataSource
import com.meidebolso.core.client.data.ClientRepositoryImpl
import com.meidebolso.core.client.data.mock.MockClientApi
import com.meidebolso.core.client.domain.ClientRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class ClientBindingsModule {
    @Binds @Singleton abstract fun bindClientDataSource(impl: MockClientApi): ClientDataSource
    @Binds @Singleton abstract fun bindClientRepository(impl: ClientRepositoryImpl): ClientRepository
}
