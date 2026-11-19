package com.meidebolso.core.service.data
import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.service.data.mock.MockServiceApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
class ServiceRepositoryImplTest {
  @Test fun listServices_returnsSeed() = runTest {
    val repo = ServiceRepositoryImpl(MockServiceApi(DemoNetworkSimulator().apply{latencyMillis=0}))
    assertThat(repo.listServices().getOrThrow().map{it.id}).contains("svc_install")
  }
}
