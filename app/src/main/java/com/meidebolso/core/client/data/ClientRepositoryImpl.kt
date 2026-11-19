package com.meidebolso.core.client.data
import com.meidebolso.core.client.domain.ClientError
import com.meidebolso.core.client.domain.ClientRepository
import com.meidebolso.core.client.domain.ClientSummary
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class ClientRepositoryImpl @Inject constructor(private val dataSource: ClientDataSource) : ClientRepository {
    override suspend fun listClients(): Result<List<ClientSummary>> = runCatching {
        dataSource.listClients().clients.map {
            ClientSummary(it.id, it.displayName, it.phoneLabel, it.openQuotes)
        }
    }.recoverCatching { throw ClientError.Unavailable(it.message ?: "Client catalog unavailable") }
}
