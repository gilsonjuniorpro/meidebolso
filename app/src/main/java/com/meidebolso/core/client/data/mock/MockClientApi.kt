package com.meidebolso.core.client.data.mock
import com.meidebolso.core.client.data.ClientDataSource
import com.meidebolso.core.client.data.dto.ListClientsResponseDto
import com.meidebolso.core.demo.DemoNetworkSimulator
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class MockClientApi @Inject constructor(private val networkSimulator: DemoNetworkSimulator) : ClientDataSource {
    override suspend fun listClients() = networkSimulator.run {
        ListClientsResponseDto(clients = ClientSeed.clients)
    }
}
