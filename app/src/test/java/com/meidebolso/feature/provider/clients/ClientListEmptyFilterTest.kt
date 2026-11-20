package com.meidebolso.feature.provider.clients

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.domain.ClientSummary
import org.junit.Test

class ClientListEmptyFilterTest {
    @Test
    fun nameQueryWithNoMatchYieldsEmptyVisibleList() {
        val content = ClientListContent(
            clients = listOf(ClientSummary("1", "Ana Paula", "(11) 1", 1)),
            nameQuery = "zzz",
        )
        assertThat(content.visibleClients).isEmpty()
    }
}
