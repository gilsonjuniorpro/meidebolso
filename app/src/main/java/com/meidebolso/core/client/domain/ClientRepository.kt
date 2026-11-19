package com.meidebolso.core.client.domain
interface ClientRepository {
    suspend fun listClients(): Result<List<ClientSummary>>
}
