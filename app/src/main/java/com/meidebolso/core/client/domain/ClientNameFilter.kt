package com.meidebolso.core.client.domain

object ClientNameFilter {
    fun filter(clients: List<ClientSummary>, query: String): List<ClientSummary> {
        val needle = query.trim()
        if (needle.isEmpty()) return clients
        return clients.filter { it.displayName.contains(needle, ignoreCase = true) }
    }
}
