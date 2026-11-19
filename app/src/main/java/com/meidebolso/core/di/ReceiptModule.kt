package com.meidebolso.core.di

import com.meidebolso.core.receipt.data.ReceiptDataSource
import com.meidebolso.core.receipt.data.ReceiptRepositoryImpl
import com.meidebolso.core.receipt.data.mock.MockReceiptApi
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ReceiptBindingsModule {
    @Binds
    @Singleton
    abstract fun bindReceiptDataSource(impl: MockReceiptApi): ReceiptDataSource

    @Binds
    @Singleton
    abstract fun bindReceiptRepository(impl: ReceiptRepositoryImpl): ReceiptRepository
}
