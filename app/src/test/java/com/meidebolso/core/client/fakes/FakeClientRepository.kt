package com.meidebolso.core.client.fakes
import com.meidebolso.core.client.domain.ClientRepository
import com.meidebolso.core.client.domain.ClientSummary
class FakeClientRepository(private val result: Result<List<ClientSummary>> = Result.success(emptyList())) : ClientRepository {
  override suspend fun listClients() = result
}
