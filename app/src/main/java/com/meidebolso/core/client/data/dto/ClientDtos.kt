package com.meidebolso.core.client.data.dto
data class ListClientsResponseDto(val clients: List<ClientDto>)
data class ClientDto(val id: String, val displayName: String, val phoneLabel: String, val openQuotes: Int)
