package com.meidebolso.core.client.data
import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.data.mock.MockClientApi
import com.meidebolso.core.demo.DemoNetworkSimulator
import kotlinx.coroutines.test.runTest
import org.junit.Test
class ClientRepositoryImplTest {
  @Test fun listClients_returnsSeed() = runTest {
    val repo = ClientRepositoryImpl(MockClientApi(DemoNetworkSimulator().apply { latencyMillis = 0 }))
    assertThat(repo.listClients().getOrThrow().map { it.id }).contains("cli_ana")
  }
}
