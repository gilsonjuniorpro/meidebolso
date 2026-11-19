package com.meidebolso.core.client.data
import com.meidebolso.core.client.data.dto.ListClientsResponseDto
interface ClientDataSource { suspend fun listClients(): ListClientsResponseDto }
