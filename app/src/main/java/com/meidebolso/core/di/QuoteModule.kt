package com.meidebolso.core.di

import com.meidebolso.core.quote.data.QuoteDataSource
import com.meidebolso.core.quote.data.QuoteRepositoryImpl
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class QuoteBindingsModule {
    @Binds
    @Singleton
    abstract fun bindQuoteDataSource(impl: MockQuoteApi): QuoteDataSource

    @Binds
    @Singleton
    abstract fun bindQuoteRepository(impl: QuoteRepositoryImpl): QuoteRepository
}
