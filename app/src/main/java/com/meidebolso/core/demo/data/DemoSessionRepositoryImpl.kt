package com.meidebolso.core.demo.data

import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.demo.domain.DemoProfile
import com.meidebolso.core.demo.domain.DemoSessionRepository
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.receipt.data.mock.MockReceiptApi
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class DemoSessionRepositoryImpl @Inject constructor(
    private val dataSource: DemoSessionPreferencesDataSource,
    private val quoteApi: MockQuoteApi,
    private val receiptApi: MockReceiptApi,
    private val networkSimulator: DemoNetworkSimulator,
) : DemoSessionRepository {
    override val activeProfile: Flow<DemoProfile?> =
        dataSource.activeProfileKey.map(DemoProfile::fromStorageKey)

    override suspend fun selectProfile(profile: DemoProfile) {
        dataSource.setActiveProfileKey(profile.storageKey)
    }

    override suspend fun clearProfile() {
        dataSource.clearActiveProfileKey()
    }

    override suspend fun resetDemo() {
        quoteApi.resetToSeed()
        receiptApi.resetToSeed()
        networkSimulator.forceFailure = false
        networkSimulator.latencyMillis = DemoNetworkSimulator.DEFAULT_LATENCY_MILLIS
        dataSource.clearActiveProfileKey()
    }
}
